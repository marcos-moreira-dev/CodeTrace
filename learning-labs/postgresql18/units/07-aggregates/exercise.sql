SELECT p.id, p.name,
       COALESCE(sum(s.quantity), 0) AS units -- SUM ignora NULL; COALESCE sustituye un resultado NULL.
FROM product p
LEFT JOIN stock s ON s.product_id = p.id
GROUP BY p.id, p.name -- Una fila de resultado por grupo.
ORDER BY p.id;

SELECT b.name, sum(s.quantity) AS units
FROM branch b
JOIN stock s ON s.branch_id = b.id
GROUP BY b.id, b.name
HAVING sum(s.quantity) >= 5 -- HAVING filtra grupos después de agregarlos.
ORDER BY b.id;

SELECT count(*) AS stock_rows, -- Cuenta todas las filas.
       sum(quantity) AS total_units -- Suma los valores no nulos.
FROM stock;

DO $$
BEGIN
    IF (SELECT sum(quantity) FROM stock) IS DISTINCT FROM 16::bigint THEN
        RAISE EXCEPTION 'Unexpected stock total';
    END IF;
    IF (SELECT count(*) FROM ( -- Subconsulta en FROM: tabla derivada.
        SELECT branch_id FROM stock GROUP BY branch_id
        HAVING sum(quantity) >= 5
    ) eligible) <> 1 THEN -- Alias de la tabla derivada.
        RAISE EXCEPTION 'Unexpected group count';
    END IF;
END $$;
