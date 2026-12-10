CREATE TABLE IF NOT EXISTS accounts (
    account_id VARCHAR(32) PRIMARY KEY,
    owner_name VARCHAR(100) NOT NULL,
    balance NUMERIC(19, 2) NOT NULL CHECK (balance >= 0)
);

INSERT INTO accounts (account_id, owner_name, balance)
VALUES
    ('ACC-100', 'Ada Lovelace', 1000.00),
    ('ACC-200', 'Grace Hopper', 500.00)
ON CONFLICT (account_id) DO NOTHING;
