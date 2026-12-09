# Inserción binaria — Java 21

## Concepto

Busca límite superior del prefijo ordenado. Reduce comparaciones, no los desplazamientos cuadráticos de peor caso. Insertar después de iguales conserva estabilidad.

## Bottom-up

1. `InsercionBinaria.java` — Definir ordenar, búsqueda semiabierta, desplazamiento e inserción.
2. `MainInsercionBinaria.java` — Ordenar 5,1,3,3,2 y ejecutar sobre vacío.

## Top-down

1. `MainInsercionBinaria.java` — Bosquejar el caso: Ordenar 5,1,3,3,2 y ejecutar sobre vacío.
2. `InsercionBinaria.java` — Definir ordenar, búsqueda semiabierta, desplazamiento e inserción.
3. `MainInsercionBinaria.java` — Completar y verificar.

Los bocetos pueden no compilar hasta completar los módulos.

## Híbrido y comprobación

Reconstruir primero un caso pequeño; completar el algoritmo y verificar casos límite. Desde PowerShell en una copia de esta carpeta con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out InsercionBinaria.java MainInsercionBinaria.java
java -cp out codetrace.practica.algoritmos.insercionbinaria.MainInsercionBinaria
```

Si falla javac, no ejecutes el cliente.

Resultado esperado:

```text
Insercion binaria: [1, 2, 3, 3, 5]
```

## Reto

Trazar inserción de una clave igual a otra.

Esta guía se consulta, no se mecanografía.

## Diagrama explicativo

![Algoritmo del ejemplo](algoritmo.svg)
