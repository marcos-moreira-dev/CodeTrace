# strategy — TypeScript

Politica es una función; Economia delega la descripción del plan, no modifica créditos.

Archivos: `Economia.ts`, `MainEconomia.ts`.

## Bottom-up

Define tipo → eco y equipo → Economia → MainEconomia.

## Top-down

Bosqueja `MainEconomia.ts` con el resultado deseado; identifica las operaciones y escribe sus colaboradores reales: `Economia.ts`. Completa el cliente al final.

## Híbrido y comprobación

Con la misma entrada, cambia la política.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.
