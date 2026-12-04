-- CodeTrace | PostgreSQL 18 | Tablas y tipos
-- Ejecutar después de 01_schema.sql y 02_seed.sql, en una base desechable.
BEGIN;

CREATE TEMP TABLE category (
    id integer PRIMARY KEY,
    name text NOT NULL,
    active boolean NOT NULL DEFAULT true
);

INSERT INTO category (id, name)
VALUES (1, 'Accessories'), (2, 'Displays');

SELECT id, name, active FROM category ORDER BY id;

DO $$
BEGIN
    IF (SELECT count(*) FROM category WHERE active) <> 2 THEN
        RAISE EXCEPTION 'Unexpected defaults';
    END IF;
END $$;

ROLLBACK;
