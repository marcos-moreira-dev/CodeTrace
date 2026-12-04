# busqueda-rangos — TypeScript

Lower y upper bound devuelven posiciones de inserción, no necesariamente una coincidencia.

Archivos: `LimitesOrdenados.ts`, `MainLimitesOrdenados.ts`.

## Bottom-up

Implementa primero el límite inferior y adapta la comparación para el superior; después el cliente.

## Top-down

Bosqueja `MainLimitesOrdenados.ts` con el resultado deseado; identifica las operaciones y escribe sus colaboradores reales: `LimitesOrdenados.ts`. Completa el cliente al final.

## Híbrido y comprobación

En [1,3,3,3,5], el rango de 3 es [1,4).

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.
