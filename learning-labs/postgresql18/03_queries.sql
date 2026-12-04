SELECT p.name,
       -- SUM agrega valores; COALESCE sustituye NULL por el primer valor no nulo.
       COALESCE(SUM(s.quantity), 0) AS total
FROM product p                           -- p es un alias de tabla.
LEFT JOIN stock s ON s.product_id = p.id -- LEFT JOIN conserva las filas de la izquierda sin coincidencia.
GROUP BY p.id, p.name                    -- Agrupa las filas antes de calcular SUM.
ORDER BY p.name;                         -- Orden ascendente por defecto.

SELECT b.name, SUM(s.quantity) AS total
FROM branch b
JOIN stock s ON s.branch_id = b.id       -- JOIN equivale a INNER JOIN: exige coincidencia.
GROUP BY b.id, b.name
ORDER BY b.name;

SELECT p.name
FROM product p
WHERE NOT EXISTS (                       -- Conserva filas para las que la subconsulta no devuelve registros.
    SELECT 1                             -- EXISTS comprueba existencia, no el valor proyectado.
    FROM stock s
    WHERE s.product_id = p.id            -- Subconsulta correlacionada con la fila exterior.
)
ORDER BY p.name;
