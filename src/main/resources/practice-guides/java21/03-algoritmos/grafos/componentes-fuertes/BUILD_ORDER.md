# Componentes fuertemente conexas — Java 21

## Concepto

Kosaraju encuentra grupos de vértices mutuamente alcanzables en un grafo dirigido. Realiza DFS por finalización, invierte aristas y recorre en orden inverso de finalización. No confundir con conectividad no dirigida.

## Bottom-up

1. `ComponentesFuertes.java` — Normalizar entrada, construir inverso, definir finalizar y recolectar, implementar kosaraju.
2. `MainComponentesFuertes.java` — Construir ciclos A-B-C y D-E, arco C→D y F aislado; canonizar salida.

## Top-down

1. `MainComponentesFuertes.java` — Bosquejar el caso: Construir ciclos A-B-C y D-E, arco C→D y F aislado; canonizar salida.
2. `ComponentesFuertes.java` — Normalizar entrada, construir inverso, definir finalizar y recolectar, implementar kosaraju.
3. `MainComponentesFuertes.java` — Completar y verificar.

Los bocetos pueden no compilar hasta completar los módulos.

## Híbrido y comprobación

Reconstruir primero un caso pequeño; completar el algoritmo y verificar casos límite. Desde PowerShell en una copia de esta carpeta con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out ComponentesFuertes.java MainComponentesFuertes.java
java -cp out codetrace.practica.grafosscc.MainComponentesFuertes
```

Si falla javac, no ejecutes el cliente.

Resultado esperado:

```text
Componentes fuertes: [[A, B, C], [D, E], [F]]
```

## Reto

Explicar por qué C→D no fusiona las componentes.

Esta guía se consulta, no se mecanografía.
