# deshacer — TypeScript

Comandos.ts representa operaciones con ejecutar y deshacer sobre un receptor.

Archivos: `Comandos.ts`, `MainCommand.ts`.

## Bottom-up

Define receptor y contrato → comando concreto → historial en cliente.

## Top-down

Bosqueja `MainCommand.ts` con el resultado deseado; identifica las operaciones y escribe sus colaboradores reales: `Comandos.ts`. Completa el cliente al final.

## Híbrido y comprobación

Ejecuta y revierte el último cambio.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.
