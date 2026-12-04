# Streams y filtros

Producto es un record interno; filter selecciona, map transforma y toList materializa. La fuente original no se modifica.

Archivos de esta unidad: `StreamsYFiltros.java`.

## Bottom-up
Record y lista → filter → map → toList → impresión.

## Top-down
Bosqueja los nombres de productos con precio menor a 10; construye después el pipeline.

## Híbrido y comprobación
Resultado [Sensor, Cable], fuente original de tamaño 3. Escribe una versión con for para comparar, sin reemplazar el ejercicio de streams.

Trabaja en una copia. Usa las instrucciones de compilación de las cabeceras de las fuentes. Cuando no haya main, crea un cliente temporal fuera de la biblioteca. Los ejemplos independientes no requieren inventar dependencias ni separar los tipos internos en archivos adicionales.

## Diagrama explicativo

![Flujo del ejemplo](pipeline.svg)
