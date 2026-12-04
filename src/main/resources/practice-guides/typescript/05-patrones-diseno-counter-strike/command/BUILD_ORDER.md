# command — TypeScript

Marcador conserva estado, SumarCt implementa el contrato reversible.

Archivos: `Comandos.ts`, `MainComandos.ts`.

## Bottom-up

Marcador → Comando → SumarCt → MainComandos.

## Top-down

Bosqueja `MainComandos.ts` con el resultado deseado; identifica las operaciones y escribe sus colaboradores reales: `Comandos.ts`. Completa el cliente al final.

## Híbrido y comprobación

Tras ejecutar CT=1 y tras deshacer CT=0.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.
