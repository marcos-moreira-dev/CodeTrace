# solicitud — TypeScript

Solicitud.ts reúne los tipos y la construcción progresiva.

Archivos: `MainBuilder.ts`, `Solicitud.ts`.

## Bottom-up

Define la solicitud → opciones → construir y validación → cliente.

## Top-down

Bosqueja `MainBuilder.ts` con el resultado deseado; identifica las operaciones y escribe sus colaboradores reales: `Solicitud.ts`. Completa el cliente al final.

## Híbrido y comprobación

Construye primero la variante mínima y luego una con opciones.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.
