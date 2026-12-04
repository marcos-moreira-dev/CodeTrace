# tipos-condicionales — TypeScript

Pick, Partial y Respuesta<T> expresan contratos de compilación; actualizar combina objetos con spread.

Archivos: `tipos_condicionales.ts`.

## Bottom-up

Define Producto, crea los alias y escribe actualizar; después las variables del ejemplo.

## Top-down

Esboza un ejemplo de entrada y salida y los tipos o funciones requeridos; implementa los pasos de la unidad. No inventes clases ni archivos para ejemplos autónomos.

## Híbrido y comprobación

Explica por qué Pick no elimina propiedades en runtime y prueba un cambio parcial.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.
