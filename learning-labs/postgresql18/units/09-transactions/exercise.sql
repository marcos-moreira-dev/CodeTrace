-- CodeTrace | PostgreSQL 18 | Transacciones y SAVEPOINT
-- Ejecutar después de 01_schema.sql y 02_seed.sql, en una base desechable.
BEGIN;

UPDATE stock SET quantity = quantity - 1
WHERE product_id = 1 AND branch_id = 1;

SAVEPOINT before_second_change;

UPDATE stock SET quantity = quantity + 1
WHERE product_id = 1 AND branch_id = 2;

SELECT branch_id, quantity FROM stock
WHERE product_id = 1 ORDER BY branch_id;

ROLLBACK TO SAVEPOINT before_second_change;

DO $$
BEGIN
    IF (SELECT quantity FROM stock WHERE product_id = 1 AND branch_id = 1)
        IS DISTINCT FROM 4 THEN RAISE EXCEPTION 'First change lost'; END IF;
    IF (SELECT quantity FROM stock WHERE product_id = 1 AND branch_id = 2)
        IS DISTINCT FROM 3 THEN RAISE EXCEPTION 'Savepoint failed'; END IF;
END $$;

ROLLBACK;

DO $$
BEGIN
    IF (SELECT sum(quantity) FROM stock) IS DISTINCT FROM 16::bigint THEN
        RAISE EXCEPTION 'Rollback failed';
    END IF;
END $$;
