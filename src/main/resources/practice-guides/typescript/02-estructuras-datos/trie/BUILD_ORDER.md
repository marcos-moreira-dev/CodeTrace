# trie — TypeScript

Los nodos almacenan hijos por carácter y una marca de palabra completa.

Archivos: `MainTrie.ts`, `Trie.ts`.

## Bottom-up

Nodo → insertar → recorrer prefijo → consultas → cliente.

## Top-down

Bosqueja `MainTrie.ts` con el resultado deseado; identifica las operaciones y escribe sus colaboradores reales: `Trie.ts`. Completa el cliente al final.

## Híbrido y comprobación

Distingue una palabra registrada de su prefijo.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.
