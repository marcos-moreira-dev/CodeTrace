SELECT p.name, b.name AS branch, s.quantity -- AS asigna un alias a la columna de salida.
FROM stock s -- Alias de tabla para calificar columnas.
JOIN product p ON p.id = s.product_id -- INNER JOIN conserva solo coincidencias según ON.
JOIN branch b ON b.id = s.branch_id
ORDER BY p.id, b.id;

SELECT p.name, s.branch_id, s.quantity
FROM product p
LEFT JOIN stock s ON s.product_id = p.id -- Conserva filas izquierdas aunque falte coincidencia.
ORDER BY p.id, s.branch_id;

SELECT p.name
FROM product p
WHERE NOT EXISTS ( -- Verdadero si la subconsulta no devuelve filas.
    SELECT 1 FROM stock s
    WHERE s.product_id = p.id -- Correlaciona la subconsulta con la fila exterior.
);

DO $$ -- Bloque anónimo de PL/pgSQL.
BEGIN
    IF (SELECT count(*) FROM product p JOIN stock s ON s.product_id = p.id) <> 4
       OR (SELECT count(*) FROM product p LEFT JOIN stock s ON s.product_id = p.id) <> 5 THEN
        RAISE EXCEPTION 'Unexpected join cardinality';
    END IF;
END $$;
