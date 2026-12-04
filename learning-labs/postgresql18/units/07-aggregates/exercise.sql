-- CodeTrace | PostgreSQL 18 | Agregados y GROUP BY
-- Ejecutar después de 01_schema.sql y 02_seed.sql, en una base desechable.
SELECT p.id, p.name, COALESCE(sum(s.quantity), 0) AS units
FROM product p
LEFT JOIN stock s ON s.product_id = p.id
GROUP BY p.id, p.name
ORDER BY p.id;

SELECT b.name, sum(s.quantity) AS units
FROM branch b
JOIN stock s ON s.branch_id = b.id
GROUP BY b.id, b.name
HAVING sum(s.quantity) >= 5
ORDER BY b.id;

SELECT count(*) AS stock_rows, sum(quantity) AS total_units
FROM stock;

DO $$
BEGIN
    IF (SELECT sum(quantity) FROM stock) IS DISTINCT FROM 16::bigint THEN
        RAISE EXCEPTION 'Unexpected stock total';
    END IF;
    IF (SELECT count(*) FROM (
        SELECT branch_id FROM stock GROUP BY branch_id
        HAVING sum(quantity) >= 5
    ) eligible) <> 1 THEN
        RAISE EXCEPTION 'Unexpected group count';
    END IF;
END $$;
