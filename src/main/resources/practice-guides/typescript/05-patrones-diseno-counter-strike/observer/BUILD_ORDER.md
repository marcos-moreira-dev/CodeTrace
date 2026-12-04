# observer — TypeScript

MarcadorObservable administra un Set de receptores; suscribir retorna la cancelación.

Archivos: `MainMarcadorObservable.ts`, `MarcadorObservable.ts`.

## Bottom-up

Tipos de evento → suscripción → anotar → cancelación → MainMarcadorObservable.

## Top-down

Bosqueja `MainMarcadorObservable.ts` con el resultado deseado; identifica las operaciones y escribe sus colaboradores reales: `MarcadorObservable.ts`. Completa el cliente al final.

## Híbrido y comprobación

Publica dos eventos y después cancela el receptor.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.
