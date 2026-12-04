BEGIN; -- Inicia una transacción.

CREATE TEMP TABLE catalog_demo ( -- Tabla temporal, visible en esta sesión.
    id integer PRIMARY KEY,
    price integer NOT NULL
);

INSERT INTO catalog_demo -- Inserta las filas producidas por SELECT.
SELECT n, n % 1000
FROM generate_series(1, 10000) AS series(n); -- Función que devuelve una serie de enteros.

ANALYZE catalog_demo; -- Actualiza estadísticas utilizadas por el planificador.

EXPLAIN (ANALYZE, BUFFERS) -- Ejecuta la consulta y muestra el plan y uso de búferes.
SELECT id FROM catalog_demo WHERE price = 99;

CREATE INDEX catalog_demo_price_idx ON catalog_demo (price); -- Crea un índice B-tree por defecto.
ANALYZE catalog_demo;

EXPLAIN (ANALYZE, BUFFERS)
SELECT id FROM catalog_demo WHERE price = 99;

DO $$
BEGIN
    IF (SELECT count(*) FROM catalog_demo WHERE price = 99) <> 10 THEN
        RAISE EXCEPTION 'Unexpected indexed query result';
    END IF;
END $$;

ROLLBACK; -- Deshace la tabla y el índice creados.
