-- Predict: Keyboard 8, Monitor 0, Mouse 8.
SELECT p.name, COALESCE(SUM(s.quantity),0) AS total FROM product p LEFT JOIN stock s ON s.product_id=p.id GROUP BY p.id,p.name ORDER BY p.name;
-- Predict: North 13, South 3.
SELECT b.name, SUM(s.quantity) AS total FROM branch b JOIN stock s ON s.branch_id=b.id GROUP BY b.id,b.name ORDER BY b.name;
-- Predict: Monitor (no stock rows).
SELECT p.name FROM product p WHERE NOT EXISTS (SELECT 1 FROM stock s WHERE s.product_id=p.id) ORDER BY p.name;
