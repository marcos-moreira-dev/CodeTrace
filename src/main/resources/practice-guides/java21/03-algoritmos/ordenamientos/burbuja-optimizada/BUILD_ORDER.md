# Burbuja optimizada — Java 21

## Concepto

La frontera se mueve al último intercambio; si no hay intercambios termina. Devuelve número de comparaciones, no tiempo. Intercambia solo ante >.

## Bottom-up

1. `BurbujaOptimizada.java` — Definir ordenar, límite, último intercambio y contador.
2. `MainBurbuja.java` — Comparar arreglo ascendente y descendente de cinco elementos.

## Top-down

1. `MainBurbuja.java` — Bosquejar el caso: Comparar arreglo ascendente y descendente de cinco elementos.
2. `BurbujaOptimizada.java` — Definir ordenar, límite, último intercambio y contador.
3. `MainBurbuja.java` — Completar y verificar.

Los bocetos pueden no compilar hasta completar los módulos.

## Híbrido y comprobación

Reconstruir primero un caso pequeño; completar el algoritmo y verificar casos límite. Desde PowerShell en una copia de esta carpeta con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out BurbujaOptimizada.java MainBurbuja.java
java -cp out codetrace.practica.algoritmos.burbuja.MainBurbuja
```

Si falla javac, no ejecutes el cliente.

Resultado esperado:

```text
Ordenado: [1, 2, 3, 4, 5]
Comparaciones: mejor=4, peor=10
```

## Reto

Derivar n-1 y n(n-1)/2 para ambos casos.

Esta guía se consulta, no se mecanografía.
