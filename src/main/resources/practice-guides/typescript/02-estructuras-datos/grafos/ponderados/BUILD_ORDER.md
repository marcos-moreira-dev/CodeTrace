# ponderados — TypeScript

Arista tiene destino y peso; el mapa contiene listas salientes, y vecinos devuelve copias.

Archivos: `GrafoPonderado.ts`, `MainGrafoPonderado.ts`.

## Bottom-up

Define Arista → mapa → conectar → vecinos → cliente.

## Top-down

Bosqueja `MainGrafoPonderado.ts` con el resultado deseado; identifica las operaciones y escribe sus colaboradores reales: `GrafoPonderado.ts`. Completa el cliente al final.

## Híbrido y comprobación

GYE tiene dos vecinos y CUE ninguno; no se agrega inversa.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.
