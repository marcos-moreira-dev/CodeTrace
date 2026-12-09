# Mochila 0/1 — Java 21

## Concepto

Cada artículo se usa cero o una vez; dp[c] guarda máximo beneficio para capacidad c. Recorrer capacidad de forma descendente impide reutilizar el artículo. Complejidad seudopolinómica O(nC).

## Bottom-up

1. `Mochila01.java` — Validar datos, inicializar dp, recorrer artículos y capacidades descendentes; definir main.
2. Comprobar en la misma fuente o con cliente temporal: Capacidad 8, pesos 2,3,4,5 y valores 3,4,5,8.

## Top-down

1. `Mochila01.java` — Partir del caso esperado: Capacidad 8, pesos 2,3,4,5 y valores 3,4,5,8.
2. Deducir contrato y completar el algoritmo: Validar datos, inicializar dp, recorrer artículos y capacidades descendentes; definir main.

La referencia contiene una fuente; no es necesario dividirla en archivos adicionales.

## Híbrido y comprobación

Reconstruir primero un caso pequeño; completar el algoritmo y verificar casos límite. Desde PowerShell en una copia de esta carpeta con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out Mochila01.java
java -cp out codetrace.practica.mochila.Mochila01
```

Si falla javac, no ejecutes el cliente.

Resultado esperado:

```text
Óptimo: 12
```

## Reto

El diagrama ilustra capacidad 4 y un artículo, no toda la entrada real.

Esta guía se consulta, no se mecanografía.

## Diagrama explicativo

![Algoritmo del ejemplo](algoritmo.svg)
