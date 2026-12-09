# Caminos sin peso — Java 21

## Concepto

BFS obtiene distancias mínimas por número de aristas y predecesores. Resultado.ruta devuelve lista vacía para destino inaccesible. componentes presupone grafo no dirigido con adyacencias simétricas.

## Bottom-up

1. `CaminosSinPeso.java` — Definir Resultado y ruta; implementar bfs y componentes.
2. `MainCaminosSinPeso.java` — Calcular saltos y ruta A-E; contar componentes de otro grafo con C aislado.

## Top-down

1. `MainCaminosSinPeso.java` — Bosquejar el caso: Calcular saltos y ruta A-E; contar componentes de otro grafo con C aislado.
2. `CaminosSinPeso.java` — Definir Resultado y ruta; implementar bfs y componentes.
3. `MainCaminosSinPeso.java` — Completar y verificar.

Los bocetos pueden no compilar hasta completar los módulos.

## Híbrido y comprobación

Reconstruir primero un caso pequeño; completar el algoritmo y verificar casos límite. Desde PowerShell en una copia de esta carpeta con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out CaminosSinPeso.java MainCaminosSinPeso.java
java -cp out codetrace.practica.recorridos.MainCaminosSinPeso
```

Si falla javac, no ejecutes el cliente.

Resultado esperado:

```text
Saltos a E: 2
Ruta a E: [A, C, E]
Componentes: 2
```

## Reto

Distinguir número de saltos de costo ponderado.

Esta guía se consulta, no se mecanografía.
