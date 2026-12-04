-- CodeTrace | PostgreSQL 18 | Vistas
-- Ejecutar después de 01_schema.sql y 02_seed.sql, en una base desechable.
BEGIN;

CREATE TEMP VIEW stock_by_product AS
SELECT p.id, p.name, COALESCE(sum(s.quantity), 0) AS units
FROM product p
LEFT JOIN stock s ON s.product_id = p.id
GROUP BY p.id, p.name;

SELECT * FROM stock_by_product ORDER BY id;

UPDATE stock SET quantity = quantity + 2
WHERE product_id = 1 AND branch_id = 1;

DO $$
BEGIN
    IF (SELECT units FROM stock_by_product WHERE id = 1)
        IS DISTINCT FROM 10::bigint THEN
        RAISE EXCEPTION 'View did not reflect update';
    END IF;
END $$;

SELECT * FROM stock_by_product ORDER BY id;

ROLLBACK;
