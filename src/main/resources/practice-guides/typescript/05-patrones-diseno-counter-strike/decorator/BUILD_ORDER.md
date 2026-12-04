# decorator — TypeScript

AvisoEquipo es una función; urgente y deRonda devuelven nuevas funciones.

Archivos: `Avisos.ts`, `MainAvisos.ts`.

## Bottom-up

Tipo → urgente → deRonda → MainAvisos.

## Top-down

Bosqueja `MainAvisos.ts` con el resultado deseado; identifica las operaciones y escribe sus colaboradores reales: `Avisos.ts`. Completa el cliente al final.

## Híbrido y comprobación

Cambia el orden y predice los prefijos.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.
