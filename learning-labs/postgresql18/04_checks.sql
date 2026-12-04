DO $$                                   -- DO ejecuta un bloque anónimo PL/pgSQL.
BEGIN
    IF (SELECT SUM(quantity) FROM stock)
        IS DISTINCT FROM 16::bigint THEN -- Comparación que también trata NULL; :: convierte el tipo.
        RAISE EXCEPTION 'Unexpected total'; -- Interrumpe el bloque con un error.
    END IF;

    IF (SELECT COUNT(*)
        FROM product p
        WHERE NOT EXISTS (
            SELECT 1 FROM stock s WHERE s.product_id = p.id
        )) <> 1 THEN
        RAISE EXCEPTION 'Unexpected missing stock';
    END IF;

    BEGIN                               -- Bloque anidado con manejo de excepciones.
        INSERT INTO stock VALUES (3, 1, -1);
        RAISE EXCEPTION 'Negative stock accepted';
    EXCEPTION WHEN check_violation THEN -- Captura el error de una restricción CHECK.
        NULL;                           -- Sentencia vacía: no realiza ninguna acción.
    END;
END $$;

BEGIN;                                  -- Inicia una transacción SQL.

UPDATE stock
SET quantity = quantity - 1             -- SET calcula el nuevo valor de la columna.
WHERE product_id = 1 AND branch_id = 1; -- WHERE limita qué filas se modifican.

UPDATE stock
SET quantity = quantity + 1
WHERE product_id = 1 AND branch_id = 2;

DO $$
BEGIN
    IF (SELECT SUM(quantity) FROM stock WHERE product_id = 1)
        IS DISTINCT FROM 8::bigint THEN
        RAISE EXCEPTION 'Transfer failed';
    END IF;
END $$;

ROLLBACK;                               -- Revierte los cambios de la transacción.

DO $$
BEGIN
    IF (SELECT quantity FROM stock WHERE product_id = 1 AND branch_id = 1)
        IS DISTINCT FROM 5 THEN
        RAISE EXCEPTION 'Rollback failed';
    END IF;
END $$;
