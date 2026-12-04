CREATE TABLE product (
    id UUID PRIMARY KEY,
    sku VARCHAR(64) NOT NULL UNIQUE,
    name VARCHAR(200) NOT NULL,
    description VARCHAR(2000) NOT NULL,
    price_minor BIGINT NOT NULL CHECK (price_minor > 0),
    stock BIGINT NOT NULL CHECK (stock >= 0),
    active BOOLEAN NOT NULL
);

CREATE TABLE inventory_reservation (
    order_id UUID PRIMARY KEY,
    status VARCHAR(20) NOT NULL CHECK (status IN ('PENDING', 'RESERVED', 'CONFIRMED', 'RELEASED', 'REJECTED'))
);

CREATE TABLE inventory_reservation_item (
    order_id UUID NOT NULL REFERENCES inventory_reservation (order_id),
    product_id UUID NOT NULL REFERENCES product (id),
    quantity INTEGER NOT NULL CHECK (quantity > 0),
    price_minor BIGINT NOT NULL CHECK (price_minor > 0),
    PRIMARY KEY (order_id, product_id)
);
