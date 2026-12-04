-- CodeTrace | PostgreSQL 18 | Consultas, filtros y orden
-- Ejecutar después de 01_schema.sql y 02_seed.sql, en una base desechable.
SELECT id, name, price
FROM product
WHERE price BETWEEN 10 AND 30
ORDER BY price, id;

SELECT id, name
FROM product
WHERE name ILIKE '%o%'
ORDER BY id;

SELECT name, price
FROM product
ORDER BY price DESC, id
LIMIT 1 OFFSET 1;

DO $$
BEGIN
    IF (SELECT array_agg(id ORDER BY price, id) FROM product
        WHERE price BETWEEN 10 AND 30)
        IS DISTINCT FROM ARRAY[2,1] THEN
        RAISE EXCEPTION 'Price filter failed';
    END IF;
    IF (SELECT id FROM product ORDER BY price DESC, id LIMIT 1 OFFSET 1)
        IS DISTINCT FROM 1 THEN
        RAISE EXCEPTION 'Pagination failed';
    END IF;
END $$;
