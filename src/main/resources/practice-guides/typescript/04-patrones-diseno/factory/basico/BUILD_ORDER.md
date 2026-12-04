# basico — TypeScript

factory.ts centraliza la creación del producto.

Archivos: `factory.ts`, `MainFactory.ts`.

## Bottom-up

Define el tipo y producto → fábrica → cliente.

## Top-down

Bosqueja `MainFactory.ts` con el resultado deseado; identifica las operaciones y escribe sus colaboradores reales: `factory.ts`. Completa el cliente al final.

## Híbrido y comprobación

Explica por qué una fábrica simple no necesita una jerarquía de creadores.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.
