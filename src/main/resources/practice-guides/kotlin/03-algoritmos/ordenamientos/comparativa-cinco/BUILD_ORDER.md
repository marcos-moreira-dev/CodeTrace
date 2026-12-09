# Comparación de ordenamientos — Kotlin 2.2

## Concepto

Cinco métodos ordenan IntArray in-place. Las pruebas comprueban orden, entradas vacías y repetidas; no miden rendimiento ni demuestran estabilidad.

## Bottom-up

1. `Ordenadores.kt` — insercion, burbuja, mezcla, heap y rapido.
2. `MainOrdenamientos.kt` — Ejecutar cada método sobre la misma entrada y casos límite.

## Top-down

1. `MainOrdenamientos.kt` — Bosquejar el resultado: Ejecutar cada método sobre la misma entrada y casos límite.
2. `Ordenadores.kt` — insercion, burbuja, mezcla, heap y rapido.
3. `MainOrdenamientos.kt` — Completar el cliente y verificar.

El orden de escritura no es el orden de compilación. Los bosquejos pueden quedar incompletos hasta definir los colaboradores. No es necesario separar tipos internos en más archivos.

## Híbrido

1. Reconstruir el contrato mínimo de la unidad.
2. Completar las operaciones y verificar un ejemplo pequeño en una copia.
3. Completar el cliente original: Ejecutar cada método sobre la misma entrada y casos límite.

## Comprobación

Con Kotlin 2.2 y JDK 21, abre PowerShell en una copia de la carpeta de esta unidad y compila únicamente sus archivos:

```powershell
kotlinc -jvm-target 21 Ordenadores.kt MainOrdenamientos.kt -include-runtime -d "$env:TEMP\ct-kotlin-unit.jar"
java -jar "$env:TEMP\ct-kotlin-unit.jar"
```

Salida esperada:

Los cinco métodos imprimen [1, 2, 3, 5, 7, 8, 9].

## Reto o precisión

Trazar el pivote final de QuickSort en datos ya ordenados.

Esta guía se consulta, no se mecanografía.
