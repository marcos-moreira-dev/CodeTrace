-- Una base desechable: no se eliminan objetos existentes.
BEGIN;
-- btree_gist permite combinar igualdad de texto y solapamiento de rangos.
CREATE EXTENSION IF NOT EXISTS btree_gist;

CREATE TABLE usuario (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nombre TEXT NOT NULL,
    login TEXT NOT NULL UNIQUE,
    clave_hash TEXT NOT NULL,
    rol TEXT NOT NULL CHECK (rol IN ('ADMIN', 'FACTURADOR')),
    activo BOOLEAN NOT NULL DEFAULT TRUE
);
CREATE TABLE emisor (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    identificacion TEXT NOT NULL UNIQUE,
    razon_social TEXT NOT NULL,
    direccion TEXT NOT NULL,
    ruc_proveedor TEXT,
    ambiente TEXT NOT NULL CHECK (ambiente IN ('SIMULACION', 'CERTIFICACION'))
);
CREATE TABLE serie_emision (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    emisor_id BIGINT NOT NULL REFERENCES emisor(id),
    establecimiento CHAR(3) NOT NULL CHECK (establecimiento ~ '^[0-9]{3}$'),
    punto CHAR(3) NOT NULL CHECK (punto ~ '^[0-9]{3}$'),
    tipo TEXT NOT NULL CHECK (tipo IN ('FACTURA', 'NOTA_CREDITO')),
    siguiente BIGINT NOT NULL DEFAULT 1 CHECK (siguiente BETWEEN 1 AND 1000000000),
    UNIQUE (emisor_id, establecimiento, punto, tipo)
);
CREATE TABLE cliente (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    tipo_identificacion TEXT NOT NULL,
    identificacion TEXT NOT NULL,
    nombre TEXT NOT NULL CHECK (length(trim(nombre)) > 0),
    direccion TEXT,
    correo TEXT,
    activo BOOLEAN NOT NULL DEFAULT TRUE,
    UNIQUE (tipo_identificacion, identificacion)
);
CREATE TABLE tarifa_tributaria (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    categoria TEXT NOT NULL,
    codigo TEXT NOT NULL,
    ambiente TEXT NOT NULL CHECK (ambiente IN ('SIMULACION','CERTIFICACION')),
    porcentaje NUMERIC(7,4) NOT NULL CHECK (porcentaje BETWEEN 0 AND 100),
    desde DATE NOT NULL,
    hasta DATE,
    CHECK (hasta IS NULL OR hasta > desde),
    -- [) incluye la fecha inicial, excluye la final; NULL representa vigencia abierta.
    EXCLUDE USING gist (categoria WITH =, ambiente WITH =, daterange(desde, hasta, '[)') WITH &&)
);
CREATE TABLE producto (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    codigo TEXT NOT NULL UNIQUE,
    descripcion TEXT NOT NULL,
    tipo TEXT NOT NULL CHECK (tipo IN ('BIEN','SERVICIO')),
    precio NUMERIC(18,6) NOT NULL CHECK (precio >= 0),
    categoria_tributaria TEXT NOT NULL,
    activo BOOLEAN NOT NULL DEFAULT TRUE
);
CREATE TABLE factura (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    cliente_id BIGINT NOT NULL REFERENCES cliente(id),
    emisor_id BIGINT NOT NULL REFERENCES emisor(id),
    serie_id BIGINT REFERENCES serie_emision(id),
    secuencial BIGINT CHECK (secuencial BETWEEN 1 AND 999999999),
    clave_solicitud UUID UNIQUE,
    fecha DATE NOT NULL,
    ambiente TEXT NOT NULL CHECK (ambiente IN ('SIMULACION','CERTIFICACION')),
    estado TEXT NOT NULL DEFAULT 'BORRADOR' CHECK (estado IN ('BORRADOR','EMITIDO','RECTIFICADO')),
    estado_sri TEXT NOT NULL DEFAULT 'NO_ENVIADO'
        CHECK (estado_sri IN ('NO_ENVIADO','PENDIENTE','PROCESANDO','AUTORIZADO','CORRECCION','INCIERTO')),
    -- Las instantáneas no cambian si se edita el catálogo de clientes.
    comprador_snapshot JSONB,
    emisor_snapshot JSONB,
    bruto NUMERIC(18,2) NOT NULL DEFAULT 0 CHECK (bruto >= 0),
    descuento NUMERIC(18,2) NOT NULL DEFAULT 0 CHECK (descuento >= 0),
    base NUMERIC(18,2) NOT NULL DEFAULT 0 CHECK (base >= 0),
    impuesto NUMERIC(18,2) NOT NULL DEFAULT 0 CHECK (impuesto >= 0),
    total NUMERIC(18,2) NOT NULL DEFAULT 0,
    CHECK (base = bruto - descuento AND total = base + impuesto),
    CHECK ((estado = 'BORRADOR' AND secuencial IS NULL AND estado_sri = 'NO_ENVIADO')
       OR (estado <> 'BORRADOR' AND serie_id IS NOT NULL AND secuencial IS NOT NULL
           AND clave_solicitud IS NOT NULL AND comprador_snapshot IS NOT NULL AND emisor_snapshot IS NOT NULL)),
    UNIQUE (serie_id, secuencial)
);
CREATE TABLE factura_detalle (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    factura_id BIGINT NOT NULL REFERENCES factura(id),
    producto_id BIGINT NOT NULL REFERENCES producto(id),
    descripcion TEXT NOT NULL,
    cantidad NUMERIC(18,6) NOT NULL CHECK (cantidad > 0),
    precio NUMERIC(18,6) NOT NULL CHECK (precio >= 0),
    tarifa_id BIGINT NOT NULL REFERENCES tarifa_tributaria(id),
    codigo_impuesto TEXT NOT NULL,
    porcentaje NUMERIC(7,4) NOT NULL CHECK (porcentaje BETWEEN 0 AND 100),
    bruto NUMERIC(18,2) NOT NULL CHECK (bruto = round(cantidad * precio, 2)),
    descuento NUMERIC(18,2) NOT NULL CHECK (descuento BETWEEN 0 AND bruto),
    base NUMERIC(18,2) NOT NULL CHECK (base = bruto - descuento),
    impuesto NUMERIC(18,2) NOT NULL CHECK (impuesto = round(base * porcentaje / 100, 2)),
    total NUMERIC(18,2) NOT NULL CHECK (total = base + impuesto)
);
CREATE TABLE factura_impuesto (
    factura_id BIGINT NOT NULL REFERENCES factura(id),
    codigo TEXT NOT NULL,
    porcentaje NUMERIC(7,4) NOT NULL CHECK (porcentaje BETWEEN 0 AND 100),
    base NUMERIC(18,2) NOT NULL CHECK (base >= 0),
    importe NUMERIC(18,2) NOT NULL CHECK (importe >= 0),
    PRIMARY KEY (factura_id, codigo, porcentaje)
);
CREATE TABLE factura_forma_pago (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    factura_id BIGINT NOT NULL REFERENCES factura(id),
    codigo TEXT NOT NULL,
    importe NUMERIC(18,2) NOT NULL CHECK (importe > 0),
    plazo_dias INTEGER NOT NULL DEFAULT 0 CHECK (plazo_dias >= 0)
);
CREATE TABLE pago (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    factura_id BIGINT NOT NULL REFERENCES factura(id),
    fecha TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    importe NUMERIC(18,2) NOT NULL CHECK (importe > 0),
    medio TEXT NOT NULL,
    clave_solicitud UUID NOT NULL UNIQUE
);
CREATE TABLE nota_credito (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    factura_id BIGINT NOT NULL UNIQUE REFERENCES factura(id),
    serie_id BIGINT NOT NULL REFERENCES serie_emision(id),
    secuencial BIGINT NOT NULL CHECK (secuencial BETWEEN 1 AND 999999999),
    motivo TEXT NOT NULL CHECK (length(trim(motivo)) > 0),
    total NUMERIC(18,2) NOT NULL CHECK (total >= 0),
    fecha DATE NOT NULL,
    UNIQUE (serie_id, secuencial)
);
CREATE TABLE nota_credito_detalle (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nota_id BIGINT NOT NULL REFERENCES nota_credito(id),
    detalle_origen BIGINT NOT NULL REFERENCES factura_detalle(id),
    importe NUMERIC(18,2) NOT NULL CHECK (importe >= 0),
    UNIQUE (nota_id, detalle_origen)
);
CREATE TABLE documento_electronico (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    factura_id BIGINT UNIQUE REFERENCES factura(id),
    nota_id BIGINT UNIQUE REFERENCES nota_credito(id),
    ambiente TEXT NOT NULL CHECK (ambiente IN ('SIMULACION','CERTIFICACION')),
    clave_acceso TEXT UNIQUE,
    estado_tarea TEXT NOT NULL DEFAULT 'PENDIENTE'
        CHECK (estado_tarea IN ('PENDIENTE','PROCESANDO','FINALIZADA','REVISAR')),
    siguiente_intento TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    xml_generado BYTEA,
    xml_firmado BYTEA,
    xml_autorizado BYTEA,
    CHECK (num_nonnulls(factura_id, nota_id) = 1)
);
CREATE TABLE evento_sri (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    documento_id BIGINT NOT NULL REFERENCES documento_electronico(id),
    fecha TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    operacion TEXT NOT NULL,
    resultado TEXT NOT NULL,
    mensaje TEXT
);
CREATE TABLE evento_auditoria (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    usuario_id BIGINT REFERENCES usuario(id),
    fecha TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    accion TEXT NOT NULL,
    entidad TEXT NOT NULL,
    entidad_id BIGINT,
    detalle JSONB NOT NULL DEFAULT '{}'::jsonb
);
-- PostgreSQL no crea automáticamente índices sobre las columnas referenciadoras.
CREATE INDEX factura_cliente_idx ON factura(cliente_id);
CREATE INDEX detalle_factura_idx ON factura_detalle(factura_id);
CREATE INDEX pago_factura_idx ON pago(factura_id);
CREATE INDEX tarea_pendiente_idx ON documento_electronico(siguiente_intento)
    WHERE estado_tarea = 'PENDIENTE';
CREATE INDEX evento_documento_idx ON evento_sri(documento_id);
COMMIT;
