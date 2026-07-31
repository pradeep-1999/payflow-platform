CREATE TABLE payments(

payment_id VARCHAR(36) PRIMARY KEY,

merchant_id VARCHAR(36) NOT NULL,

order_id VARCHAR(100) NOT NULL UNIQUE,

amount DECIMAL(18,2) NOT NULL,

currency VARCHAR(10) NOT NULL,

payment_method VARCHAR(30),

status VARCHAR(30),

idempotency_key VARCHAR(100) UNIQUE,

description VARCHAR(255),

created_at TIMESTAMP NOT NULL,

updated_at TIMESTAMP NOT NULL

);

CREATE INDEX idx_payment_order
ON payments(order_id);

CREATE INDEX idx_payment_merchant
ON payments(merchant_id);

CREATE INDEX idx_payment_status
ON payments(status);