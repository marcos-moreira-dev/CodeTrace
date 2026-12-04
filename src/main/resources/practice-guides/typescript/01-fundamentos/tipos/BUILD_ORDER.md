# tipos — TypeScript

interfaces.ts muestra forma estructural y propiedad opcional; narrowing.ts discrimina Resultado por ok, sin salida propia.

Archivos: `interfaces.ts`, `narrowing.ts`.

## Bottom-up

Define Producto y subtotal; luego, en el otro archivo, las dos variantes de Resultado y mostrar.

## Top-down

Esboza un ejemplo de entrada y salida y los tipos o funciones requeridos; implementa los pasos de la unidad. No inventes clases ni archivos para ejemplos autónomos.

## Híbrido y comprobación

Subtotal 24. Para narrowing, agrega llamadas temporales para ok:true y ok:false.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.
