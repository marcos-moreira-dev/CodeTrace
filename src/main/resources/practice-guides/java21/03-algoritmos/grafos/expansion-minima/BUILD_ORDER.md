# Árbol y bosque de expansión mínima

Kruskal ordena aristas y usa UnionFind; Prim usa una cola de prioridad para extender componentes. Ambos minimizan costo de conexión global, no distancias desde un origen.

## Bottom-up

1. `UnionFind.java`
2. `ExpansionMinima.java`
3. `MainExpansionMinima.java`

UnionFind → records Arista y Resultado → validar → Kruskal → Prim → cliente.

## Top-down

Bosqueja el uso en `MainExpansionMinima.java`. Después escribe `UnionFind.java`, `ExpansionMinima.java` y completa los clientes. El bosquejo inicial puede no compilar.

## Híbrido

UnionFind → records Arista y Resultado → validar → Kruskal → Prim → cliente. Comprueba el caso pequeño antes de incorporar la siguiente operación.

## Reto

En la red del cliente ambos costos son 8; al añadir un sexto vértice aislado quedan dos componentes.

Compila en una copia de las referencias con los comandos de las cabeceras. Ejecuta el cliente y compara la salida esperada.
