-- ============================================================
--  Script de inicialização do banco (executado 1x pelo Docker)
-- ============================================================

CREATE TABLE IF NOT EXISTS products (
    id          BIGSERIAL PRIMARY KEY,
    name        VARCHAR(100) NOT NULL,
    description VARCHAR(255),
    price       NUMERIC(10,2) NOT NULL,
    stock       INTEGER NOT NULL DEFAULT 0,
    created_at  TIMESTAMP NOT NULL,
    updated_at  TIMESTAMP
);

-- Insere dados de exemplo
INSERT INTO products (name, description, price, stock, created_at, updated_at)
VALUES
    ('Notebook Dell XPS', 'Intel Core i7, 16GB RAM, 512GB SSD', 4500.00, 10, NOW(), NOW()),
    ('Mouse Logitech MX3', 'Mouse sem fio ergonômico', 350.00, 25, NOW(), NOW()),
    ('Teclado Mecânico', 'Switch Cherry MX Red, RGB', 450.00, 3, NOW(), NOW()),
    ('Monitor 27" 4K',    'IPS, 144Hz, HDR400', 2800.00, 5, NOW(), NOW()),
    ('Headset Gamer',     '7.1 Surround, cancelamento de ruído', 299.00, 2, NOW(), NOW())
ON CONFLICT DO NOTHING;


TRUNCATE TABLE products RESTART IDENTITY;

INSERT INTO products (name, description, price, stock, created_at, updated_at)
VALUES
    ('Notebook Dell XPS', 'Intel Core i7, 16GB RAM, 512GB SSD', 4500.00, 10, NOW(), NOW()),
    ('Mouse Logitech MX3', 'Mouse sem fio ergonômico', 350.00, 25, NOW(), NOW()),
    ('Teclado Mecanico', 'Switch Cherry MX Red, RGB', 450.00, 3, NOW(), NOW()),
    ('Monitor 27 4K', 'IPS, 144Hz, HDR400', 2800.00, 5, NOW(), NOW()),
    ('Headset Gamer', '7.1 Surround, cancelamento de ruido', 299.00, 2, NOW(), NOW());