-- Pruebas desechables: una violación esperada se captura dentro de un subbloque.
BEGIN;
DO $$
DECLARE f BIGINT; p BIGINT; t BIGINT; c BIGINT; e BIGINT;
BEGIN
    SELECT id INTO c FROM cliente WHERE identificacion='CLIENTE-A';
    SELECT id INTO e FROM emisor WHERE identificacion='EMISOR-DEMO';
    SELECT id INTO p FROM producto WHERE codigo='TEC';
    SELECT id INTO t FROM tarifa_tributaria WHERE codigo='DEMO_10';
    INSERT INTO factura(cliente_id,emisor_id,fecha,ambiente,bruto,descuento,base,impuesto,total)
    VALUES(c,e,'2026-12-04','SIMULACION',50,5,45,4.50,49.50) RETURNING id INTO f;
    INSERT INTO factura_detalle(factura_id,producto_id,descripcion,cantidad,precio,tarifa_id,
        codigo_impuesto,porcentaje,bruto,descuento,base,impuesto,total)
    VALUES(f,p,'Teclado USB',2,25,t,'DEMO_10',10,50,5,45,4.50,49.50);
    BEGIN
        UPDATE factura_detalle SET descuento=60 WHERE factura_id=f;
        RAISE EXCEPTION 'Debió rechazar descuento excesivo';
    EXCEPTION WHEN check_violation THEN NULL;
    END;
    BEGIN
        UPDATE factura_detalle SET impuesto=1 WHERE factura_id=f;
        RAISE EXCEPTION 'Debió rechazar impuesto incorrecto';
    EXCEPTION WHEN check_violation THEN NULL;
    END;
    BEGIN
        INSERT INTO tarifa_tributaria(categoria,codigo,ambiente,porcentaje,desde)
        VALUES('DEMO_GRAVADO','OTRA','SIMULACION',5,'2026-12-01');
        RAISE EXCEPTION 'Debió rechazar vigencia superpuesta';
    EXCEPTION WHEN exclusion_violation THEN NULL;
    END;
    BEGIN
        INSERT INTO pago(factura_id,importe,medio,clave_solicitud)
        VALUES(f,-1,'DEMO','00000000-0000-4000-8000-000000000001');
        RAISE EXCEPTION 'Debió rechazar pago negativo';
    EXCEPTION WHEN check_violation THEN NULL;
    END;
    RAISE NOTICE 'Restricciones de dominio verificadas';
END $$;
ROLLBACK;
