-- CodeTrace | PostgreSQL 18 | CRUD
-- Ejecutar después de 01_schema.sql y 02_seed.sql, en una base desechable.
BEGIN;

INSERT INTO product (id, name, price)
VALUES (4, 'Cable', 4.50)
RETURNING id, name, price;

SELECT name, price FROM product WHERE id = 4;

UPDATE product SET price = 5.00
WHERE id = 4
RETURNING id, price;

DO $$
BEGIN
    IF (SELECT price FROM product WHERE id = 4)
        IS DISTINCT FROM 5.00::numeric THEN
        RAISE EXCEPTION 'Update failed';
    END IF;
END $$;

DELETE FROM product WHERE id = 4 RETURNING id;

DO $$
BEGIN
    IF EXISTS (SELECT 1 FROM product WHERE id = 4) THEN
        RAISE EXCEPTION 'Delete failed';
    END IF;
END $$;

ROLLBACK;
