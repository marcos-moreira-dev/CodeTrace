SELECT id, name, price
FROM product
WHERE price BETWEEN 10 AND 30 -- BETWEEN incluye ambos extremos.
ORDER BY price, id; -- La segunda columna desempata.

SELECT id, name
FROM product
WHERE name ILIKE '%o%' -- ILIKE ignora mayúsculas/minúsculas; % admite cualquier secuencia.
ORDER BY id;

SELECT name, price
FROM product
ORDER BY price DESC, id -- DESC ordena de mayor a menor.
LIMIT 1 OFFSET 1; -- Omite una fila y devuelve como máximo una.

DO $$
BEGIN
    -- ARRAY_AGG reúne los valores en un arreglo con el orden indicado.
    IF (SELECT array_agg(id ORDER BY price, id) FROM product
        WHERE price BETWEEN 10 AND 30)
        IS DISTINCT FROM ARRAY[2,1] THEN -- Compara incluso si un operando es NULL.
        RAISE EXCEPTION 'Price filter failed';
    END IF;
    IF (SELECT id FROM product ORDER BY price DESC, id LIMIT 1 OFFSET 1)
        IS DISTINCT FROM 1 THEN
        RAISE EXCEPTION 'Pagination failed';
    END IF;
END $$;
