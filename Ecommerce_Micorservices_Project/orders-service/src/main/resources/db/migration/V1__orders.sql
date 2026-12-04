CREATE TABLE customer_cart (
    customer_subject text PRIMARY KEY
);

CREATE TABLE cart_line (
    customer_subject text NOT NULL REFERENCES customer_cart (customer_subject),
    product_id uuid NOT NULL,
    quantity integer NOT NULL CHECK (quantity BETWEEN 1 AND 999),
    PRIMARY KEY (customer_subject, product_id)
);

CREATE TABLE customer_order (
    id uuid PRIMARY KEY,
    customer_subject text NOT NULL REFERENCES customer_cart (customer_subject),
    idempotency_key varchar(128) NOT NULL,
    status varchar(30) NOT NULL CHECK (status IN (
        'PENDING_INVENTORY', 'PENDING_PAYMENT', 'CONFIRMING_INVENTORY',
        'RELEASING_INVENTORY', 'CONFIRMED', 'FAILED'
    )),
    payment_method varchar(10) NOT NULL CHECK (payment_method IN ('APPROVE', 'DECLINE')),
    amount_minor bigint CHECK (amount_minor > 0),
    currency varchar(3) NOT NULL CHECK (currency = 'INR'),
    failure_reason text,
    created_at timestamptz NOT NULL DEFAULT CURRENT_TIMESTAMP,
    UNIQUE (customer_subject, idempotency_key)
);

CREATE INDEX customer_order_owner_created_idx ON customer_order (customer_subject, created_at DESC, id DESC);

CREATE TABLE order_line (
    order_id uuid NOT NULL REFERENCES customer_order (id),
    product_id uuid NOT NULL,
    quantity integer NOT NULL CHECK (quantity BETWEEN 1 AND 999),
    price_minor bigint CHECK (price_minor > 0),
    PRIMARY KEY (order_id, product_id)
);
