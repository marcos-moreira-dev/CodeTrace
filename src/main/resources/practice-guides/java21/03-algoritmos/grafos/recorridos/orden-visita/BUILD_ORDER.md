# BFS y DFS — Java 21

## Concepto

BFS usa FIFO y marca al encolar. DFS usa LIFO, inserta vecinos en orden inverso y marca al extraer. El orden depende de los vecinos; la pila puede contener entradas duplicadas y crecer hasta O(E).

## Bottom-up

1. `Recorridos.java` — Implementar bfs y dfs sobre mapas de adyacencias.
2. `MainRecorridos.java` — Construir A→B,C; B→D; C→E; recorrer desde A.

## Top-down

1. `MainRecorridos.java` — Bosquejar el caso: Construir A→B,C; B→D; C→E; recorrer desde A.
2. `Recorridos.java` — Implementar bfs y dfs sobre mapas de adyacencias.
3. `MainRecorridos.java` — Completar y verificar.

Los bocetos pueden no compilar hasta completar los módulos.

## Híbrido y comprobación

Reconstruir primero un caso pequeño; completar el algoritmo y verificar casos límite. Desde PowerShell en una copia de esta carpeta con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out Recorridos.java MainRecorridos.java
java -cp out codetrace.practica.recorridos.MainRecorridos
```

Si falla javac, no ejecutes el cliente.

Resultado esperado:

```text
BFS: [A, B, C, D, E]
DFS: [A, B, D, C, E]
```

## Reto

Cambiar orden de vecinos; añadir un ciclo y observar visitados.

Esta guía se consulta, no se mecanografía.

## Diagrama explicativo

![Algoritmo del ejemplo](algoritmo.svg)
