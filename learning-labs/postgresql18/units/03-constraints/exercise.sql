-- CodeTrace | PostgreSQL 18 | Restricciones e integridad
-- Ejecutar después de 01_schema.sql y 02_seed.sql, en una base desechable.
BEGIN;

DO $$
BEGIN
    BEGIN
        INSERT INTO product VALUES (1, 'Duplicate', 5);
        RAISE EXCEPTION 'Duplicate primary key accepted';
    EXCEPTION WHEN unique_violation THEN NULL;
    END;

    BEGIN
        INSERT INTO product VALUES (99, 'Mouse', 5);
        RAISE EXCEPTION 'Duplicate name accepted';
    EXCEPTION WHEN unique_violation THEN NULL;
    END;

    BEGIN
        INSERT INTO stock VALUES (999, 1, 1);
        RAISE EXCEPTION 'Missing product accepted';
    EXCEPTION WHEN foreign_key_violation THEN NULL;
    END;

    BEGIN
        INSERT INTO product VALUES (99, NULL, 5);
        RAISE EXCEPTION 'Null accepted';
    EXCEPTION WHEN not_null_violation THEN NULL;
    END;

    BEGIN
        INSERT INTO product VALUES (99, 'Invalid', -1);
        RAISE EXCEPTION 'Negative price accepted';
    EXCEPTION WHEN check_violation THEN NULL;
    END;

    IF (SELECT count(*) FROM product) <> 3 THEN
        RAISE EXCEPTION 'Invalid insert changed product';
    END IF;
END $$;

ROLLBACK;
