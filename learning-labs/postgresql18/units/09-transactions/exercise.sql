BEGIN; -- Inicia una transacción.

UPDATE stock
SET quantity = quantity - 1
WHERE product_id = 1 AND branch_id = 1;

SAVEPOINT before_second_change; -- Define un punto de recuperación dentro de la transacción.

UPDATE stock
SET quantity = quantity + 1
WHERE product_id = 1 AND branch_id = 2;

SELECT branch_id, quantity FROM stock
WHERE product_id = 1 ORDER BY branch_id;

ROLLBACK TO SAVEPOINT before_second_change; -- Revierte solo los cambios posteriores al punto.

DO $$
BEGIN
    IF (SELECT quantity FROM stock WHERE product_id = 1 AND branch_id = 1)
        IS DISTINCT FROM 4 THEN
        RAISE EXCEPTION 'First change lost';
    END IF;
    IF (SELECT quantity FROM stock WHERE product_id = 1 AND branch_id = 2)
        IS DISTINCT FROM 3 THEN
        RAISE EXCEPTION 'Savepoint failed';
    END IF;
END $$;

ROLLBACK; -- Revierte todos los cambios aún pendientes y finaliza la transacción.

DO $$
BEGIN
    IF (SELECT sum(quantity) FROM stock) IS DISTINCT FROM 16::bigint THEN
        RAISE EXCEPTION 'Rollback failed';
    END IF;
END $$;
