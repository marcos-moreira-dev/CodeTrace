-- JOIN por categoría y rango temporal; no se asume que la tarifa vigente sea histórica.
SELECT p.codigo, p.descripcion, p.precio, t.codigo AS codigo_impuesto, t.porcentaje
FROM producto p
JOIN tarifa_tributaria t ON t.categoria = p.categoria_tributaria
WHERE t.ambiente = 'SIMULACION'
  AND daterange(t.desde,t.hasta,'[)') @> DATE '2026-12-04'
ORDER BY p.codigo;

-- El agregado previo evita multiplicar detalles por pagos al hacer JOIN.
WITH cobros AS (
    SELECT factura_id, SUM(importe) AS recibido FROM pago GROUP BY factura_id
)
SELECT f.id, f.total, COALESCE(c.recibido,0) AS recibido,
       f.total - COALESCE(c.recibido,0) AS saldo_antes_de_correcciones
FROM factura f LEFT JOIN cobros c ON c.factura_id = f.id
ORDER BY f.id;
