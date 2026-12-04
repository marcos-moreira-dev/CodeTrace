# Factory Method: exportadores

CreadorReporte fija publicar y deja crearExportador a las subclases. Los exportadores devuelven cadenas; el punto y coma representa una separación ilustrativa, no un archivo CSV real.

## Bottom-up
1. `ExportadorResultado.java`
2. `ExportadorTexto.java`
3. `ExportadorCsv.java`
4. `CreadorReporte.java`
5. `CreadorTexto.java`
6. `CreadorCsv.java`
7. `MainFactoryMethodCS.java`

## Top-down
Bosqueja `MainFactoryMethodCS.java` para entender el resultado; define los contratos y tipos anteriores, implementa sus colaboradores y vuelve al cliente.

## Híbrido
Implementa el formato texto, extrae el creador abstracto y agrega el formato CSV.

## Reto
Comprueba ambos formatos para 7 rondas; no hay escritura a disco.

Compila desde la raíz Java 21 con los comandos de las cabeceras. Trabaja en una copia.
