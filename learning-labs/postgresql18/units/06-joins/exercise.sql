-- CodeTrace | PostgreSQL 18 | JOIN y ausencia de relaciones
-- Ejecutar después de 01_schema.sql y 02_seed.sql, en una base desechable.
SELECT p.name, b.name AS branch, s.quantity
FROM stock s
JOIN product p ON p.id = s.product_id
JOIN branch b ON b.id = s.branch_id
ORDER BY p.id, b.id;

SELECT p.name, s.branch_id, s.quantity
FROM product p
LEFT JOIN stock s ON s.product_id = p.id
ORDER BY p.id, s.branch_id;

SELECT p.name
FROM product p
WHERE NOT EXISTS (
    SELECT 1 FROM stock s WHERE s.product_id = p.id
);

DO $$
BEGIN
    IF (SELECT count(*) FROM product p JOIN stock s ON s.product_id = p.id) <> 4
       OR (SELECT count(*) FROM product p LEFT JOIN stock s ON s.product_id = p.id) <> 5 THEN
        RAISE EXCEPTION 'Unexpected join cardinality';
    END IF;
END $$;
