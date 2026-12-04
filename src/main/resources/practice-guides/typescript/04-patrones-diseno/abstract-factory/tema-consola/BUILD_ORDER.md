# tema-consola — TypeScript

Familias.ts agrupa contratos y productos de tema coherente.

Archivos: `Familias.ts`, `MainAbstractFactory.ts`.

## Bottom-up

Define contratos → primera familia → segunda → cliente.

## Top-down

Bosqueja `MainAbstractFactory.ts` con el resultado deseado; identifica las operaciones y escribe sus colaboradores reales: `Familias.ts`. Completa el cliente al final.

## Híbrido y comprobación

Cambia de familia sin cambiar el consumidor.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.
