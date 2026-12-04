-- Migración incremental: un número de versión permite detectar ediciones obsoletas.
BEGIN;
ALTER TABLE factura ADD COLUMN version INTEGER NOT NULL DEFAULT 0 CHECK (version >= 0);
COMMIT;
