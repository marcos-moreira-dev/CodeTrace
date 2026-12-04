-- Identifica la intención de corrección independientemente del número de documento.
BEGIN;
ALTER TABLE nota_credito ADD COLUMN clave_solicitud UUID UNIQUE NOT NULL;
COMMIT;
