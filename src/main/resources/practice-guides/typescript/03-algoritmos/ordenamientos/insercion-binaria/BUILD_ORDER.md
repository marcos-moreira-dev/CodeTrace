# insercion-binaria — TypeScript

Busca la posición de inserción en el prefijo ordenado; aún hay desplazamientos.

Archivos: `InsercionBinaria.ts`, `MainInsercionBinaria.ts`.

## Bottom-up

Guarda clave → búsqueda binaria → desplazamientos → inserción → cliente.

## Top-down

Bosqueja `MainInsercionBinaria.ts` con el resultado deseado; identifica las operaciones y escribe sus colaboradores reales: `InsercionBinaria.ts`. Completa el cliente al final.

## Híbrido y comprobación

Traza [1,3,5,3]; elige posición después del primer 3.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.
