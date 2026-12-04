# cola-circular — TypeScript

Dos implementaciones independientes: cola_circular.ts usa números y dos índices; ColaCircular.ts es genérica y calcula la posición con inicio+cantidad. MainColaCircular usa la genérica.

Archivos: `cola_circular.ts`, `ColaCircular.ts`, `MainColaCircular.ts`.

## Bottom-up

Estudia la variante numérica primero; después la genérica, su constructor, encolar y extraer; finalmente MainColaCircular.

## Top-down

Bosqueja `MainColaCircular.ts` con el resultado deseado; identifica las operaciones y escribe sus colaboradores reales: `cola_circular.ts`, `ColaCircular.ts`. Completa el cliente al final.

## Híbrido y comprobación

Con capacidad 3, extrae e inserta de nuevo y dibuja la reutilización circular.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.
