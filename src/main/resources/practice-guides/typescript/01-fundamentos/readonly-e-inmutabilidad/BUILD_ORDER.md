# readonly-e-inmutabilidad — TypeScript

Punto es Readonly en el sistema de tipos; trasladar devuelve otro objeto. No equivale a Object.freeze.

Archivos: `readonly_e_inmutabilidad.ts`.

## Bottom-up

Define Punto, implementa trasladar y compara ambos valores.

## Top-down

Esboza un ejemplo de entrada y salida y los tipos o funciones requeridos; implementa los pasos de la unidad. No inventes clases ni archivos para ejemplos autónomos.

## Híbrido y comprobación

(5,10) pasa a (7,7); inicial no cambia.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.
