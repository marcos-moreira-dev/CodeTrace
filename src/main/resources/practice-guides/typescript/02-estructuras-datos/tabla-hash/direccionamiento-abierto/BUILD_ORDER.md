# direccionamiento-abierto — TypeScript

El sondeo lineal busca otra posición cuando hay colisión; la tabla tiene capacidad fija.

Archivos: `HashAbierto.ts`, `MainHashAbierto.ts`.

## Bottom-up

Arreglos → hash inicial → insertar/actualizar → buscar → cliente.

## Top-down

Bosqueja `MainHashAbierto.ts` con el resultado deseado; identifica las operaciones y escribe sus colaboradores reales: `HashAbierto.ts`. Completa el cliente al final.

## Híbrido y comprobación

Comprueba claves distintas que colisionen y una búsqueda ausente.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.
