CREATE TABLE tb_user (
    id UUID PRIMARY KEY,
    username VARCHAR(255) NOT NULL UNIQUE,
    name VARCHAR(255) NOT NULL,
    password VARCHAR(255) NOT NULL,
    creation_date_time TIMESTAMP NOT NULL
);

CREATE TABLE tb_order (
    id UUID PRIMARY KEY,
    user_id UUID NOT NULL,
    creation_date_time TIMESTAMP NOT NULL,
    status VARCHAR(50) NOT NULL,
    total_amount NUMERIC(12, 2) NOT NULL,

    CONSTRAINT fk_order_user
        FOREIGN KEY (user_id)
        REFERENCES tb_user(id)
);
