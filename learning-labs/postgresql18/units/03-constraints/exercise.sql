BEGIN; -- Inicia una transacción.

DO $$ -- Ejecuta PL/pgSQL sin crear una función permanente.
BEGIN
    BEGIN -- Un bloque con EXCEPTION revierte sus cambios si captura un error.
        INSERT INTO product VALUES (1, 'Duplicate', 5);
        RAISE EXCEPTION 'Duplicate primary key accepted';
    EXCEPTION WHEN unique_violation THEN NULL; -- Captura una infracción de unicidad.
    END;

    BEGIN
        INSERT INTO product VALUES (99, 'Mouse', 5);
        RAISE EXCEPTION 'Duplicate name accepted';
    EXCEPTION WHEN unique_violation THEN NULL;
    END;

    BEGIN
        INSERT INTO stock VALUES (999, 1, 1);
        RAISE EXCEPTION 'Missing product accepted';
    EXCEPTION WHEN foreign_key_violation THEN NULL; -- Captura una referencia inexistente.
    END;

    BEGIN
        INSERT INTO product VALUES (99, NULL, 5);
        RAISE EXCEPTION 'Null accepted';
    EXCEPTION WHEN not_null_violation THEN NULL; -- Captura la infracción de NOT NULL.
    END;

    BEGIN
        INSERT INTO product VALUES (99, 'Invalid', -1);
        RAISE EXCEPTION 'Negative price accepted';
    EXCEPTION WHEN check_violation THEN NULL; -- Captura la infracción de CHECK.
    END;

    IF (SELECT count(*) FROM product) <> 3 THEN -- COUNT(*) cuenta filas; <> significa distinto.
        RAISE EXCEPTION 'Invalid insert changed product';
    END IF;
END $$;

ROLLBACK; -- Revierte la transacción.
