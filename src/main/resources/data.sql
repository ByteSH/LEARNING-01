-- ============================================================
-- LEARNING-01 : sample seed data for the `products` table
-- Runs on every startup, after Hibernate creates/updates the schema.
-- Inserts rows ONLY when the table is empty, so restarts never
-- duplicate data and your own edits/deletes are preserved.
-- ============================================================

INSERT INTO products (name, price, quantity)
SELECT seed.name, seed.price, seed.quantity
FROM (
    SELECT 'Wireless Mouse' AS name, 799.00 AS price, 25 AS quantity
    UNION ALL SELECT 'Mechanical Keyboard', 2499.00, 15
    UNION ALL SELECT 'USB-C Hub', 1899.00, 10
    UNION ALL SELECT 'Bluetooth Headphones', 3499.00, 8
    UNION ALL SELECT 'Laptop Stand', 1299.00, 20
    UNION ALL SELECT '27-inch Monitor', 15999.00, 5
) AS seed
WHERE NOT EXISTS (SELECT 1 FROM products);
