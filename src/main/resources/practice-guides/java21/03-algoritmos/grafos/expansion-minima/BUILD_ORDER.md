# Prim y Kruskal — Java 21

## Concepto

Un bosque mínimo conecta cada componente de un grafo no dirigido minimizando suma de pesos, no distancia entre dos nodos. Kruskal usa UnionFind por rango; Prim una cola de prioridad y frontera local. Admite pesos negativos.

## Bottom-up

1. `UnionFind.java` — Definir encontrar, unir por rango y componentes.
2. `ExpansionMinima.java` — Definir Arista, Resultado, validar, kruskal y prim.
3. `MainExpansionMinima.java` — Comparar costo 8 y cuatro aristas; añadir un sexto vértice aislado.

## Top-down

1. `MainExpansionMinima.java` — Bosquejar el caso: Comparar costo 8 y cuatro aristas; añadir un sexto vértice aislado.
2. `ExpansionMinima.java` — Definir Arista, Resultado, validar, kruskal y prim.
3. `UnionFind.java` — Definir encontrar, unir por rango y componentes.
4. `MainExpansionMinima.java` — Completar y verificar.

Los bocetos pueden no compilar hasta completar los módulos.

## Híbrido y comprobación

Reconstruir primero un caso pequeño; completar el algoritmo y verificar casos límite. Desde PowerShell en una copia de esta carpeta con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out UnionFind.java ExpansionMinima.java MainExpansionMinima.java
java -cp out codetrace.practica.grafosmst.MainExpansionMinima
```

Si falla javac, no ejecutes el cliente.

Resultado esperado:

```text
Prim y Kruskal imprimen sus aristas y costo 8.
Seis vértices, dos componentes: 2
```

## Reto

Comparar la DSU por rango de esta unidad con la DSU por tamaño de estructuras de datos.

Esta guía se consulta, no se mecanografía.
