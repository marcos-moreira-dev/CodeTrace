BEGIN;
-- Datos intencionadamente ficticios: no son identificaciones tributarias válidas.
INSERT INTO emisor(identificacion, razon_social, direccion, ambiente)
VALUES ('EMISOR-DEMO', 'Delta Informática (ficticia)', 'Dirección de práctica', 'SIMULACION');
INSERT INTO serie_emision(emisor_id, establecimiento, punto, tipo)
SELECT id, '001', '001', tipo FROM emisor
CROSS JOIN (VALUES ('FACTURA'), ('NOTA_CREDITO')) AS tipos(tipo);
INSERT INTO cliente(tipo_identificacion, identificacion, nombre, correo)
VALUES ('DEMO', 'CLIENTE-A', 'Cliente de práctica', 'cliente@example.test');
INSERT INTO tarifa_tributaria(categoria,codigo,ambiente,porcentaje,desde)
VALUES ('DEMO_GRAVADO','DEMO_10','SIMULACION',10,'2026-01-01'),
       ('DEMO_CERO','DEMO_0','SIMULACION',0,'2026-01-01');
INSERT INTO producto(codigo,descripcion,tipo,precio,categoria_tributaria)
VALUES ('TEC','Teclado USB','BIEN',25,'DEMO_GRAVADO'),
       ('MANT','Mantenimiento de ejemplo','SERVICIO',50,'DEMO_CERO');
COMMIT;
