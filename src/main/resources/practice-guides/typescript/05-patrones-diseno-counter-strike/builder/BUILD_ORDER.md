# builder — TypeScript

Configurador acumula opciones y devuelve Sala readonly.

Archivos: `MainSala.ts`, `Sala.ts`.

## Bottom-up

Sala → opciones iniciales → métodos que retornan this → construir → MainSala.

## Top-down

Bosqueja `MainSala.ts` con el resultado deseado; identifica las operaciones y escribe sus colaboradores reales: `Sala.ts`. Completa el cliente al final.

## Híbrido y comprobación

Cambia rondas y comprueba la validación.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.
