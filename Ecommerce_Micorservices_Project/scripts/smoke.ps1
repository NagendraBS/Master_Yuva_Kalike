param(
    [string]$GatewayUrl = 'http://localhost:8080',
    [string]$KeycloakUrl = 'http://localhost:8088',
    [ValidateRange(10, 600)]
    [int]$TimeoutSeconds = 180
)

$ErrorActionPreference = 'Stop'
$GatewayUrl = $GatewayUrl.TrimEnd('/')
$KeycloakUrl = $KeycloakUrl.TrimEnd('/')

function Wait-ForEndpoint([string]$Url) {
    $deadline = [DateTime]::UtcNow.AddSeconds($TimeoutSeconds)
    $reason = 'Endpoint did not respond'
    do {
        try {
            return Invoke-RestMethod -Uri $Url -TimeoutSec 5
        } catch {
            $reason = $_.Exception.Message
            Start-Sleep -Seconds 2
        }
    } while ([DateTime]::UtcNow -lt $deadline)
    throw "Timed out waiting for $Url. $reason"
}

function Get-LoginHeaders([string]$Username) {
    $token = Invoke-RestMethod -Uri "$KeycloakUrl/realms/ecommerce/protocol/openid-connect/token" `
        -Method Post -ContentType 'application/x-www-form-urlencoded' -Body @{
            grant_type = 'password'
            client_id = 'ecommerce-cli'
            username = $Username
            password = 'demo-password'
        } -TimeoutSec 10
    return @{ Authorization = "Bearer $($token.access_token)" }
}

function Invoke-Api {
    param(
        [string]$Path,
        [string]$Method = 'Get',
        [hashtable]$Headers = @{},
        [hashtable]$Body
    )
    $request = @{
        Uri = "$GatewayUrl$Path"
        Method = $Method
        Headers = $Headers
        TimeoutSec = 10
    }
    if ($PSBoundParameters.ContainsKey('Body')) {
        $request.ContentType = 'application/json'
        $request.Body = $Body | ConvertTo-Json -Compress
    }
    Invoke-RestMethod @request
}

function Assert-HttpStatus {
    param([int]$Expected, [scriptblock]$Action)
    try {
        $null = & $Action
    } catch {
        $response = $_.Exception.Response
        if ($null -ne $response -and [int]$response.StatusCode -eq $Expected) {
            return
        }
        throw
    }
    throw "Expected HTTP $Expected but the API request succeeded."
}

function New-Checkout([string]$Method, [string]$Key) {
    $headers = $alice.Clone()
    $headers['Idempotency-Key'] = $Key
    Invoke-Api -Path '/api/orders' -Method Post -Headers $headers -Body @{ paymentMethod = $Method }
}

function Wait-ForOrder([string]$OrderId, [string]$ExpectedStatus) {
    $deadline = [DateTime]::UtcNow.AddSeconds($TimeoutSeconds)
    do {
        $order = Invoke-Api -Path "/api/orders/$OrderId" -Headers $alice
        if ($order.status -eq $ExpectedStatus) {
            return $order
        }
        if ($order.status -in @('CONFIRMED', 'FAILED')) {
            throw "Order $OrderId ended with $($order.status), expected $ExpectedStatus."
        }
        Start-Sleep -Seconds 1
    } while ([DateTime]::UtcNow -lt $deadline)
    throw "Order $OrderId did not reach $ExpectedStatus within $TimeoutSeconds seconds."
}

function Assert-Stock([string]$ProductId, [int]$Expected) {
    $product = Invoke-Api -Path "/api/products/$ProductId"
    if ($null -eq $product.stock -or $product.stock -ne $Expected) {
        throw "Product $ProductId has stock $($product.stock), expected $Expected."
    }
}

$null = Wait-ForEndpoint "$GatewayUrl/actuator/health/readiness"
$null = Wait-ForEndpoint "$GatewayUrl/api/products"
$null = Wait-ForEndpoint "$KeycloakUrl/realms/ecommerce/.well-known/openid-configuration"
Assert-HttpStatus -Expected 401 -Action { Invoke-Api -Path '/api/cart' }

$alice = Get-LoginHeaders 'alice'
$bob = Get-LoginHeaders 'bob'
$admin = Get-LoginHeaders 'admin'
$cart = Invoke-Api -Path '/api/cart' -Headers $alice
if ($cart.items.Count -gt 0) {
    throw "The demo account alice already has cart items. Empty its cart before running the smoke test."
}
$testRun = [Guid]::NewGuid().ToString('N').Substring(0, 12)
$productInput = @{
    sku = "SMOKE-$testRun"
    name = "Smoke test product $testRun"
    description = 'Temporary checkout demonstration product'
    priceMinor = 199900
    stock = 2
}

Assert-HttpStatus -Expected 403 -Action {
    Invoke-Api -Path '/api/products' -Method Post -Headers $alice -Body $productInput
}
$product = Invoke-Api -Path '/api/products' -Method Post -Headers $admin -Body $productInput
if (-not $product.id) {
    throw 'Catalog did not return a product ID.'
}
$productId = $product.id
$cartItemPath = "/api/cart/items/$productId"
Assert-Stock $productId 2

$null = Invoke-Api -Path $cartItemPath -Method Put -Headers $alice -Body @{ quantity = 1 }
$approved = New-Checkout 'APPROVE' "$testRun-approved"
$retry = New-Checkout 'APPROVE' "$testRun-approved"
if (-not $approved.id -or $approved.id -ne $retry.id) {
    throw 'Checkout retry did not return the same order ID.'
}
Assert-HttpStatus -Expected 409 -Action { New-Checkout 'DECLINE' "$testRun-approved" }
$confirmed = Wait-ForOrder $approved.id 'CONFIRMED'
if ($confirmed.amountMinor -ne $productInput.priceMinor -or $confirmed.currency -ne 'INR') {
    throw 'Confirmed order total did not match the catalog price.'
}
Assert-Stock $productId 1
Assert-HttpStatus -Expected 404 -Action {
    Invoke-Api -Path "/api/orders/$($approved.id)" -Headers $bob
}
Write-Host 'Verified successful checkout, idempotency, pricing, and customer isolation.'

$null = Invoke-Api -Path $cartItemPath -Method Put -Headers $alice -Body @{ quantity = 1 }
$declined = New-Checkout 'DECLINE' "$testRun-declined"
$declinedOrder = Wait-ForOrder $declined.id 'FAILED'
if ($declinedOrder.failureReason -ne 'PAYMENT_DECLINED') {
    throw "Expected a payment decline, received $($declinedOrder.failureReason)."
}
Assert-Stock $productId 1
Write-Host 'Verified declined payment and stock restoration.'

$null = Invoke-Api -Path $cartItemPath -Method Put -Headers $alice -Body @{ quantity = 2 }
$outOfStock = New-Checkout 'APPROVE' "$testRun-out-of-stock"
$rejectedOrder = Wait-ForOrder $outOfStock.id 'FAILED'
if ($rejectedOrder.failureReason -notlike "Requested quantity is unavailable for product $productId*") {
    throw "Expected an inventory rejection, received $($rejectedOrder.failureReason)."
}
Assert-Stock $productId 1
Write-Host 'Verified stock rejection and stock consistency.'
