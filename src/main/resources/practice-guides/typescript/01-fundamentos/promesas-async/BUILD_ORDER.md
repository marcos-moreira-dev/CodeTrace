# promesas-async — TypeScript

calcularTotal devuelve Promise<number>; throw se convierte en rechazo de la promesa.

Archivos: `promesas_async.ts`.

## Bottom-up

Escribe la función async, valida importe, luego main con await y catch.

## Top-down

Esboza un ejemplo de entrada y salida y los tipos o funciones requeridos; implementa los pasos de la unidad. No inventes clases ni archivos para ejemplos autónomos.

## Híbrido y comprobación

20 produce 23; prueba un negativo en una copia y observa el rechazo.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.

## Diagrama explicativo

![Flujo conceptual](promesa.svg)
