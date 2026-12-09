# Dijkstra con cola de prioridad — Java 21

## Concepto

Grafo dirigido con costos enteros no negativos. Valida todas las aristas, descarta entradas obsoletas de PriorityQueue y evita desbordamiento. Integer.MAX_VALUE representa infinito; no representa rutas con costo igual o mayor ni reconstruye caminos.

## Bottom-up

1. `Dijkstra.java` — Definir Arista, validar grafo, inicializar distancias, cola y relajación; escribir main.
2. Comprobar en la misma fuente o con cliente temporal: Calcular distancias desde 0 y rechazar peso negativo en componente aislado.

## Top-down

1. `Dijkstra.java` — Partir del caso esperado: Calcular distancias desde 0 y rechazar peso negativo en componente aislado.
2. Deducir contrato y completar el algoritmo: Definir Arista, validar grafo, inicializar distancias, cola y relajación; escribir main.

La referencia contiene una fuente; no es necesario dividirla en archivos adicionales.

## Híbrido y comprobación

Reconstruir primero un caso pequeño; completar el algoritmo y verificar casos límite. Desde PowerShell en una copia de esta carpeta con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out Dijkstra.java
java -cp out Dijkstra
```

Si falla javac, no ejecutes el cliente.

Resultado esperado:

```text
[0, 2, 5]
```

## Reto

Trazar 0→1→2 frente a 0→2; mantener inicio válido.

Esta guía se consulta, no se mecanografía.

## Diagrama explicativo

![Algoritmo del ejemplo](algoritmo.svg)
