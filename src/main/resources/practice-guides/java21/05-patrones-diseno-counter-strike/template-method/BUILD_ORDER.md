# Template Method: reportes

ProcesoReporte fija generar: encabezado y detalle. Las subclases cambian esos pasos. El formato CSV es una representación de consola, no un archivo.

## Bottom-up
1. `ProcesoReporte.java`
2. `ReporteTexto.java`
3. `ReporteCsv.java`
4. `MainTemplateCS.java`

## Top-down
Bosqueja `MainTemplateCS.java` para entender el resultado; define los contratos y tipos anteriores, implementa sus colaboradores y vuelve al cliente.

## Híbrido
Crea el reporte de texto, extrae los pasos comunes y agrega la variante CSV.

## Reto
Comprueba los formatos con el mismo mapa y puntuación.

Compila desde la raíz Java 21 con los comandos de las cabeceras. Trabaja en una copia.
