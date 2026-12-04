# basico — TypeScript

La estrategia es comportamiento intercambiable; TS puede representarla mediante funciones.

Archivos: `MainStrategy.ts`, `strategy.ts`.

## Bottom-up

Define el tipo de estrategia → implementación → cliente.

## Top-down

Bosqueja `MainStrategy.ts` con el resultado deseado; identifica las operaciones y escribe sus colaboradores reales: `strategy.ts`. Completa el cliente al final.

## Híbrido y comprobación

Cambia la política conservando la entrada.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.
