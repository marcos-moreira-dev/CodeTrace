# Caminos mínimos: tres estrategias

GrafoPesado representa aristas dirigidas. Resultado guarda distancias y predecesores. Dijkstra exige pesos no negativos, Bellman-Ford rechaza ciclos negativos alcanzables y Floyd-Warshall estudia todos los pares.

## Bottom-up

1. `GrafoPesado.java`
2. `CaminosMinimos.java`
3. `MainCaminosMinimos.java`
4. `MainCasosLimite.java`

Grafo y validación → inicializar y Resultado → Dijkstra → Bellman-Ford → Floyd-Warshall → clientes, uno por uno.

## Top-down

Bosqueja el uso en `MainCaminosMinimos.java`. Después escribe `GrafoPesado.java`, `CaminosMinimos.java` y completa los clientes. El bosquejo inicial puede no compilar.

## Híbrido

Grafo y validación → inicializar y Resultado → Dijkstra → Bellman-Ford → Floyd-Warshall → clientes, uno por uno. Comprueba el caso pequeño antes de incorporar la siguiente operación.

## Reto

El cliente encuentra 0→2→1→3→4 con costo 7. Predice qué ocurre con un vértice aislado.

Compila en una copia de las referencias con los comandos de las cabeceras. Ejecuta el cliente y compara la salida esperada.
