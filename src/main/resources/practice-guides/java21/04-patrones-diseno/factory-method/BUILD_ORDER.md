# Factory Method — guía de construcción

**Objetivo:** Dejar que una subclase decida qué exportador crea.

Exportador define la operación. CreadorExportadores conserva preparar y delega la creación a CreadorTexto, que devuelve ExportadorTexto.

## Bottom-up — recomendado para una primera reconstrucción

1. `Exportador.java`
2. `ExportadorTexto.java`
3. `CreadorExportadores.java`
4. `CreadorTexto.java`
5. `MainFactoryMethod.java`

## Top-down — bosquejar antes de implementar

1. `MainFactoryMethod.java`
2. `CreadorExportadores.java`
3. `Exportador.java`
4. `CreadorTexto.java`
5. `ExportadorTexto.java`

El cliente inicial es un boceto: puede no compilar hasta completar sus colaboradores. Vuelve al cliente para verificar el comportamiento.

## Híbrido

Implementa el exportador de texto; agrega el creador abstracto que usa crear(); conecta su subclase.

## Verificación

Compila la unidad completa con el comando de sus cabeceras, en una copia. Ejecuta su cliente; conserva las salidas y las comprobaciones existentes.

**Reto:** Agrega otro exportador y su creador sin tocar preparar.
