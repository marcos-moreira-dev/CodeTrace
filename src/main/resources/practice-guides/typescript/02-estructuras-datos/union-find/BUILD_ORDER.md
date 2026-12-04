# union-find — TypeScript

Representantes y unión de conjuntos permiten comprobar conectividad.

Archivos: `MainUnionFind.ts`, `UnionFind.ts`.

## Bottom-up

Inicializa padre y tamaños/rangos usados → representante → unión → consulta → cliente.

## Top-down

Bosqueja `MainUnionFind.ts` con el resultado deseado; identifica las operaciones y escribe sus colaboradores reales: `UnionFind.ts`. Completa el cliente al final.

## Híbrido y comprobación

Une 0–1 y 1–2; verifica que 0 y 2 queden conectados.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.
