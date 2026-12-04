# Template Method — guía de construcción

**Objetivo:** Compartir el orden de creación de un reporte con formatos diferentes.

ProcesoReporte fija el algoritmo ejecutar: encabezado, detalle y pie. Las subclases implementan los pasos; pie es un hook. El título se transmite a detalle. El CSV acepta títulos simples sin comas, comillas ni saltos de línea; no es un escritor CSV general. El cliente comprueba también un título distinto de ventas.

## Bottom-up — recomendado para una primera reconstrucción

1. `ProcesoReporte.java`
2. `ReporteTexto.java`
3. `ReporteCsv.java`
4. `MainTemplateMethod.java`

## Top-down — bosquejar antes de implementar

1. `MainTemplateMethod.java`
2. `ProcesoReporte.java`
3. `ReporteTexto.java`
4. `ReporteCsv.java`

El cliente inicial es un boceto: puede no compilar hasta completar sus colaboradores. Vuelve al cliente para verificar el comportamiento.

## Híbrido

Primero crea un reporte de texto; extrae el esqueleto de ProcesoReporte; añade el CSV.

## Verificación

Compila la unidad completa con el comando de sus cabeceras, en una copia. Ejecuta su cliente; conserva las salidas y las comprobaciones existentes.

**Reto:** Ejecuta los formatos; observa qué pasos son iguales y cuáles cambian.
