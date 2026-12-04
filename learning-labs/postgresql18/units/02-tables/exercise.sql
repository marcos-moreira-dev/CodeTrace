BEGIN; -- Abre una transacción.

CREATE TEMP TABLE category ( -- TEMP limita la tabla a la sesión.
    id integer PRIMARY KEY, -- Identificador único, no nulo.
    name text NOT NULL, -- No admite NULL.
    active boolean NOT NULL DEFAULT true -- DEFAULT se aplica si se omite la columna.
);

INSERT INTO category (id, name) -- Lista explícita de columnas de destino.
VALUES (1, 'Accessories'), (2, 'Displays');

SELECT id, name, active -- Proyección: columnas del resultado.
FROM category
ORDER BY id;

DO $$ -- Bloque anónimo PL/pgSQL.
BEGIN
    IF (SELECT count(*) FROM category WHERE active) <> 2 THEN
        RAISE EXCEPTION 'Unexpected defaults';
    END IF;
END $$;

ROLLBACK; -- Revierte también la creación de la tabla.
