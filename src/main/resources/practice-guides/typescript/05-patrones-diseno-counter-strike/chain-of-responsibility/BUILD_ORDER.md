# chain-of-responsibility — TypeScript

Manejador decide si responde o pasa al siguiente; crearCadena compone eslabones.

Archivos: `Cadena.ts`, `MainCadena.ts`.

## Bottom-up

TipoAviso y Aviso → Manejador → crearCadena → MainCadena.

## Top-down

Bosqueja `MainCadena.ts` con el resultado deseado; identifica las operaciones y escribe sus colaboradores reales: `Cadena.ts`. Completa el cliente al final.

## Híbrido y comprobación

Un aviso otro recorre la cadena sin encontrar responsable.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.
