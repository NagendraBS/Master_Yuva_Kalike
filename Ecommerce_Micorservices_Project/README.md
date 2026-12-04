# E-commerce microservices

An API-first Java 17 project inspired by the e-commerce backend in the [Udemy course outline](https://www.udemy.com/course/java-spring-boot-microservices-with-spring-cloud-k8s-docker/). Browse products, manage a cart, and submit an order that reserves stock and runs a simulated payment. The project uses the Spring Boot 4.0.10 and Spring Cloud 2025.1.5 pair from the [Spring Cloud release documentation](https://docs.spring.io/spring-cloud-release/reference/2025.1/index.html).

## Run locally

Install Docker with Compose v2 and run these commands from the project root. The first build downloads Maven dependencies and container images.

```powershell
docker compose up --build -d --wait
powershell -NoProfile -ExecutionPolicy Bypass -File .\scripts\smoke.ps1
docker compose down
```

The gateway is at `http://localhost:8080` and Keycloak is at `http://localhost:8088`. The smoke script waits for the gateway, discovery-backed catalog route, and Keycloak. It creates a product and exercises the approved, declined, and out-of-stock paths, duplicate checkout, permissions, and stock reconciliation. Run it with a fresh demo cart or after the previous smoke run completed. Compose preserves its database and broker volumes between runs.

For a development build outside Docker, install JDK 17+ and Maven 3.9+, then run `mvn verify`. In IntelliJ, open the root `pom.xml` as a Maven project and select a Java 17+ project SDK. The Maven tests run without a container stack. Docker Compose runs the application dependencies.

## Architecture

```mermaid
flowchart LR
    Client["API client"] -->|Sign in| Keycloak
    Client -->|HTTP with JWT| Gateway["Spring Cloud Gateway"]
    Gateway --> Catalog["Catalog and Inventory"]
    Gateway --> Orders["Cart and Orders"]
    Catalog --> CatalogDB[("Catalog DB")]
    Orders --> OrdersDB[("Orders DB")]
    Payments["Payments simulator"] --> PaymentsDB[("Payments DB")]
    Keycloak --> IdentityDB[("Keycloak DB")]
    Orders <-->|Checkout commands and outcomes| Rabbit["RabbitMQ"]
    Catalog <-->|Inventory commands and outcomes| Rabbit
    Payments <-->|Payment commands and outcomes| Rabbit
    Eureka -.->|Compose service discovery| Gateway
    Config["Config Server"] -.->|Compose shared configuration| Gateway
```

| Component | Responsibility |
|---|---|
| Catalog and Inventory | Owns product metadata, current prices, available stock, and reservations. Locks all affected product rows in a consistent order before reserving stock. |
| Cart and Orders | Owns each customer's cart, immutable order price snapshots, and the checkout state machine. |
| Payments | Records one simulated authorization outcome per order. Set the checkout payment method to `APPROVE` or `DECLINE` to exercise either outcome. |
| Keycloak | Owns login and customer/admin roles. The gateway, Catalog, and Orders validate token signature, issuer, and audience. Orders derives ownership from the token subject. |
| Gateway | Publishes the product, cart, and order API under one origin. App instances can register with Eureka in Compose or use Kubernetes Service DNS. |

Stock and pricing belong together because checkout must capture both in one transaction. Each component has its own PostgreSQL database and credentials, with one PostgreSQL instance shared by the local deployment. This allows local transactions while exposing the way failures span service boundaries. A single deployable application would have lower operational overhead. The microservice boundaries here serve the course goal of practicing service discovery, event delivery, and failure recovery.

Orders coordinates checkout so clients can retrieve a single authoritative order state. Every state change that sends a message writes that message to a local outbox in the same transaction. A publisher retries pending rows and marks them sent after a broker acknowledgement and successful routing. A consumer claims a message ID in its inbox in the same transaction as its business changes. Redelivery after an interruption therefore does not repeat the change. A message that repeatedly fails processing goes to the service's `.dead` queue. A stuck checkout can be investigated using its order ID and the service logs, then retried after fixing the cause.

```mermaid
sequenceDiagram
    participant C as Customer
    participant O as Orders
    participant I as Catalog and Inventory
    participant P as Payments
    C->>O: POST /api/orders with Idempotency-Key
    O-->>C: 202 Accepted with order ID
    O->>I: Reserve inventory via RabbitMQ
    alt Stock unavailable
        I-->>O: Inventory rejected
        Note over O: FAILED
    else Reserved at current price
        I-->>O: Reserved lines and prices
        O->>P: Authorize payment via RabbitMQ
        alt Accepted
            P-->>O: Payment approved
            O->>I: Confirm inventory
            I-->>O: Inventory confirmed
            Note over O: CONFIRMED
        else Declined
            P-->>O: Payment declined
            O->>I: Release inventory
            I-->>O: Inventory released
            Note over O: FAILED
        end
    end
    C->>O: GET /api/orders/{id}
    O-->>C: Current status and order details
```

## Implementation sequence

1. Set up the Maven reactor, pin Java and Spring dependencies, and define the REST and message contracts.
2. Implement the product catalog, cart, and order history with service-owned PostgreSQL databases and Flyway migrations.
3. Implement checkout state transitions, reservation and release, simulated payment, a transactional outbox, and idempotent consumption.
4. Add Keycloak, JWT and role enforcement, gateway routing, Eureka discovery, and shared configuration.
5. Package the services with Docker Compose. Add Kubernetes resources, probes, persistence, and Prometheus scraping for Compose.
6. Verify the Maven reactor and database migrations, and provide a smoke script to exercise the deployed checkout flow.

## API

| Method and path | Access | Request |
|---|---|---|
| `GET /api/products` | Public | Optional `q`, `page`, and `size` |
| `GET /api/products/{id}` | Public | Product UUID |
| `POST /api/products` | Admin | `sku`, `name`, `description`, `priceMinor`, `stock`, optional `active` |
| `PUT /api/products/{id}` | Admin | Product fields |
| `DELETE /api/products/{id}` | Admin | Soft-deactivate the product |
| `GET /api/cart` | Customer | Current customer's cart |
| `PUT /api/cart/items/{productId}` | Customer | `{"quantity":1}` |
| `DELETE /api/cart/items/{productId}` | Customer | Remove the cart line |
| `POST /api/orders` | Customer | `Idempotency-Key` header and `{"paymentMethod":"APPROVE"}` |
| `GET /api/orders` | Customer | Current customer's orders |
| `GET /api/orders/{id}` | Customer | Current customer's order status and lines |

Prices are integer minor units in INR. The checkout price is the catalog price captured at reservation. A successful submission clears the submitted cart and returns `202 Accepted`. Use the same idempotency key when retrying that submission.

For local API exploration, the Keycloak client is `ecommerce-cli`. Demo customers are `alice` and `bob`, and the catalog admin is `admin`. The demo password is `demo-password` for each account. Local demo credentials and the password grant exist for CLI exercises. The realm also enables PKCE for a future browser client.

```powershell
$token = (Invoke-RestMethod -Method Post -Uri 'http://localhost:8088/realms/ecommerce/protocol/openid-connect/token' -Body @{
    grant_type = 'password'
    client_id = 'ecommerce-cli'
    username = 'alice'
    password = 'demo-password'
}).access_token
$headers = @{ Authorization = "Bearer $token" }
Invoke-RestMethod 'http://localhost:8080/api/products'
Invoke-RestMethod 'http://localhost:8080/api/cart' -Headers $headers
```

## Monitoring

Actuator exposes health and readiness for deployment probes and Prometheus metrics for the gateway and business services. Start the optional scrape service with `docker compose --profile observability up -d` after the application stack. Prometheus is available at `http://localhost:9090`.

## Kubernetes

Use a local cluster with a default storage class, `kubectl` with Kustomize, and access to the application images. Build the Compose-tagged images, then make the four application images available to your cluster. For example, use `kind load docker-image` or `minikube image load` for the corresponding cluster.

```powershell
docker compose build
kubectl apply -k deploy
kubectl -n ecommerce get pods
```

The application image tags are `ecommerce/api-gateway:local`, `ecommerce/catalog-service:local`, `ecommerce/orders-service:local`, and `ecommerce/payments-service:local`. Use a separate terminal for each port forward and run the smoke script with the same URLs.

```powershell
kubectl -n ecommerce port-forward service/api-gateway 8080:8080
kubectl -n ecommerce port-forward service/keycloak 8088:8080
```

Kubernetes uses Service DNS, a ConfigMap for common environment settings, Secrets for local credentials, and persistent volumes for PostgreSQL and RabbitMQ. Compose runs Eureka and Config Server as a separate Spring Cloud exercise. Both deployments are local learning environments.

## Course topics for follow-on exercises

The running project covers Spring REST APIs, validation, database migrations, PostgreSQL, gateway routing, discovery, central configuration, Keycloak, JWT, RabbitMQ, Actuator, Prometheus, Docker, and Kubernetes. The transactional data access uses Spring JDBC so locking and idempotent inserts are visible in the SQL. Follow-on exercises from the course include Spring Data JPA and MongoDB, synchronous calls with OpenFeign and Resilience4j, Kafka with Spring Cloud Stream, and tracing dashboards with Zipkin or Grafana.
