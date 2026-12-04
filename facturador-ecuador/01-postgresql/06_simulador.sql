-- El simulador conserva su propia recepción, como si fuera un servicio independiente.
-- No se utiliza para almacenar respuestas oficiales.
BEGIN;
ALTER TABLE documento_electronico ADD COLUMN escenario_demo TEXT
    CHECK (escenario_demo IN ('ACEPTAR','RECHAZAR','RESPUESTA_PERDIDA'));
CREATE TABLE recepcion_demo (
    documento_id BIGINT PRIMARY KEY REFERENCES documento_electronico(id),
    identificador TEXT NOT NULL UNIQUE,
    huella_xml CHAR(64) NOT NULL,
    resultado TEXT NOT NULL CHECK (resultado IN ('AUTORIZADO','CORRECCION')),
    fecha TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);
COMMIT;
