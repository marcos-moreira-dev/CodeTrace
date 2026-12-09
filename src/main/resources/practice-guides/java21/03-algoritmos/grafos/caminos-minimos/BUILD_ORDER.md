# Tres algoritmos de caminos mínimos — Java 21

## Concepto

Dijkstra exige pesos no negativos en todo el grafo; Bellman-Ford admite negativos y rechaza ciclos negativos alcanzables; Floyd-Warshall calcula todos los pares y rechaza cualquier ciclo negativo. Los dos primeros devuelven distancias y predecesores; el tercero una matriz.

## Bottom-up

1. `GrafoPesado.java` — Definir aristas, listas, validación y consultas.
2. `CaminosMinimos.java` — Definir Resultado, inicializar, Dijkstra con heap, Bellman-Ford y Floyd-Warshall.
3. `MainCaminosMinimos.java` — Comparar ruta y costo A-E, contrastar pesos negativos.
4. `MainCasosLimite.java` — Comprobar destino inaccesible y rechazo de ciclos negativos.

## Top-down

1. `MainCaminosMinimos.java` — Bosquejar el caso: Comparar ruta y costo A-E, contrastar pesos negativos.
2. `MainCasosLimite.java` — Bosquejar el caso: Comprobar destino inaccesible y rechazo de ciclos negativos.
3. `CaminosMinimos.java` — Definir Resultado, inicializar, Dijkstra con heap, Bellman-Ford y Floyd-Warshall.
4. `GrafoPesado.java` — Definir aristas, listas, validación y consultas.
5. `MainCaminosMinimos.java` — Completar y verificar.
6. `MainCasosLimite.java` — Completar y verificar.

Los bocetos pueden no compilar hasta completar los módulos.

## Híbrido y comprobación

Reconstruir primero un caso pequeño; completar el algoritmo y verificar casos límite. Desde PowerShell en una copia de esta carpeta con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out GrafoPesado.java CaminosMinimos.java MainCaminosMinimos.java MainCasosLimite.java
java -cp out codetrace.practica.grafoscaminos.MainCaminosMinimos
java -cp out codetrace.practica.grafoscaminos.MainCasosLimite
```

Si falla javac, no ejecutes el cliente.

Resultado esperado:

```text
Ruta A-E: [0, 2, 1, 3, 4]
Dijkstra: 7.0
Bellman-Ford: 7.0
Floyd-Warshall: 7.0
Bellman-Ford con arista negativa: 2.0
Dijkstra rechaza pesos negativos correctamente

Destino inaccesible: infinito y sin ruta
Bellman-Ford detectó ciclo negativo
Floyd-Warshall detectó ciclo negativo
```

## Reto

Trazar pesos 1+2+1+3; distinguir un ciclo de un ciclo de suma negativa.

Esta guía se consulta, no se mecanografía.
