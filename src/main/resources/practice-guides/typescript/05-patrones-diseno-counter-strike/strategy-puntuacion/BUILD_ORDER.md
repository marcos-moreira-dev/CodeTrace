# strategy-puntuacion — TypeScript

Regla es una función y puntos delega en ella; los multiplicadores son ficticios.

Archivos: `MainReglas.ts`, `Reglas.ts`.

## Bottom-up

Tipo → funciones casual y competitiva → puntos → MainReglas.

## Top-down

Bosqueja `MainReglas.ts` con el resultado deseado; identifica las operaciones y escribe sus colaboradores reales: `Reglas.ts`. Completa el cliente al final.

## Híbrido y comprobación

Dos victorias producen 4 y 6.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.
