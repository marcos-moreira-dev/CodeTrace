# comparativa-cinco — TypeScript

La misma entrada sirve para comparar cinco algoritmos; una prueba funcional no es un benchmark.

Archivos: `MainOrdenamientos.ts`, `Ordenadores.ts`.

## Bottom-up

Implementa cada método de Ordenadores.ts por separado; después MainOrdenamientos.ts.

## Top-down

Bosqueja `MainOrdenamientos.ts` con el resultado deseado; identifica las operaciones y escribe sus colaboradores reales: `Ordenadores.ts`. Completa el cliente al final.

## Híbrido y comprobación

Compara estabilidad, memoria y peor caso.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.
