-- CodeTrace | PostgreSQL 18 | Índices y EXPLAIN
-- Ejecutar después de 01_schema.sql y 02_seed.sql, en una base desechable.
BEGIN;

CREATE TEMP TABLE catalog_demo (
    id integer PRIMARY KEY,
    price integer NOT NULL
);

INSERT INTO catalog_demo
SELECT n, n % 1000 FROM generate_series(1, 10000) AS series(n);

ANALYZE catalog_demo;

EXPLAIN (ANALYZE, BUFFERS)
SELECT id FROM catalog_demo WHERE price = 99;

CREATE INDEX catalog_demo_price_idx ON catalog_demo (price);
ANALYZE catalog_demo;

EXPLAIN (ANALYZE, BUFFERS)
SELECT id FROM catalog_demo WHERE price = 99;

DO $$
BEGIN
    IF (SELECT count(*) FROM catalog_demo WHERE price = 99) <> 10 THEN
        RAISE EXCEPTION 'Unexpected indexed query result';
    END IF;
END $$;

ROLLBACK;
