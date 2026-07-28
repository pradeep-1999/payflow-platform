CREATE TABLE merchants (

    merchant_id VARCHAR(36) PRIMARY KEY,

    business_name VARCHAR(200) NOT NULL,

    email VARCHAR(150) NOT NULL UNIQUE,

    mobile VARCHAR(20) NOT NULL UNIQUE,

    api_key VARCHAR(100) NOT NULL UNIQUE,

    secret_key VARCHAR(200) NOT NULL,

    status VARCHAR(20) NOT NULL,

    created_at TIMESTAMP NOT NULL,

    updated_at TIMESTAMP NOT NULL

);