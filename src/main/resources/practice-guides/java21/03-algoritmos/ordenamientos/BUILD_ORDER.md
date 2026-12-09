# Comparativa de cinco ordenamientos — Java 21

## Concepto

Inserción, burbuja, mezcla, heap y quicksort modifican el arreglo. Mezcla usa auxiliar; quicksort elige pivote final. Las pruebas funcionales no demuestran tiempos asintóticos ni estabilidad.

## Bottom-up

1. `Ordenadores.java` — Implementar insercion, burbuja, mezcla, heap y rapido con sus auxiliares.
2. `MainOrdenamientos.java` — Aplicar métodos a copias iguales; comprobar vacío y repetidos.

## Top-down

1. `MainOrdenamientos.java` — Bosquejar el caso: Aplicar métodos a copias iguales; comprobar vacío y repetidos.
2. `Ordenadores.java` — Implementar insercion, burbuja, mezcla, heap y rapido con sus auxiliares.
3. `MainOrdenamientos.java` — Completar y verificar.

Los bocetos pueden no compilar hasta completar los módulos.

## Híbrido y comprobación

Reconstruir primero un caso pequeño; completar el algoritmo y verificar casos límite. Desde PowerShell en una copia de esta carpeta con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out Ordenadores.java MainOrdenamientos.java
java -cp out codetrace.practica.ordenamientos.MainOrdenamientos
```

Si falla javac, no ejecutes el cliente.

Resultado esperado:

```text
Insercion: [1, 2, 3, 5, 7, 8, 9]
Burbuja: [1, 2, 3, 5, 7, 8, 9]
Mezcla: [1, 2, 3, 5, 7, 8, 9]
HeapSort: [1, 2, 3, 5, 7, 8, 9]
QuickSort: [1, 2, 3, 5, 7, 8, 9]
```

## Reto

Contrastar memoria auxiliar, estabilidad y peor caso de quicksort.

Esta guía se consulta, no se mecanografía.
