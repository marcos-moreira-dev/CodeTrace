BEGIN; -- Abre la transacción.

CREATE TEMP VIEW stock_by_product AS -- Vista temporal: almacena la consulta, no sus filas.
SELECT p.id, p.name, COALESCE(sum(s.quantity), 0) AS units
FROM product p
LEFT JOIN stock s ON s.product_id = p.id
GROUP BY p.id, p.name;

SELECT * -- * proyecta todas las columnas de la vista.
FROM stock_by_product
ORDER BY id;

UPDATE stock
SET quantity = quantity + 2 -- La vista ordinaria leerá los valores modificados.
WHERE product_id = 1 AND branch_id = 1;

DO $$
BEGIN
    IF (SELECT units FROM stock_by_product WHERE id = 1)
        IS DISTINCT FROM 10::bigint THEN
        RAISE EXCEPTION 'View did not reflect update';
    END IF;
END $$;

SELECT * FROM stock_by_product ORDER BY id;

ROLLBACK; -- Revierte UPDATE y CREATE VIEW.
