# dijkstra — TypeScript

La versión básica busca linealmente el vértice de menor distancia; exige pesos finitos no negativos y destinos válidos.

Archivos: `dijkstra.ts`.

## Bottom-up

Valida grafo y origen → inicializa distancias → selecciona mínimo → relaja aristas → cliente.

## Top-down

Esboza un ejemplo de entrada y salida y los tipos o funciones requeridos; implementa los pasos de la unidad. No inventes clases ni archivos para ejemplos autónomos.

## Híbrido y comprobación

El ejemplo devuelve [0,2]; prueba un peso negativo en un componente inaccesible.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.
