# Inserción binaria — Kotlin 2.2

## Concepto

Se busca la posición por límite superior del prefijo ordenado y se desplazan elementos. Menos comparaciones no implica tiempo total O(n log n).

## Bottom-up

1. `InsercionBinaria.kt` — InsercionBinaria.ordenar: búsqueda, desplazamiento e inserción.
2. `MainInsercionBinaria.kt` — Ordenar 5,1,3,3,2 y comprobar entrada vacía.

## Top-down

1. `MainInsercionBinaria.kt` — Bosquejar el resultado: Ordenar 5,1,3,3,2 y comprobar entrada vacía.
2. `InsercionBinaria.kt` — InsercionBinaria.ordenar: búsqueda, desplazamiento e inserción.
3. `MainInsercionBinaria.kt` — Completar el cliente y verificar.

El orden de escritura no es el orden de compilación. Los bosquejos pueden quedar incompletos hasta definir los colaboradores. No es necesario separar tipos internos en más archivos.

## Híbrido

1. Reconstruir el contrato mínimo de la unidad.
2. Completar las operaciones y verificar un ejemplo pequeño en una copia.
3. Completar el cliente original: Ordenar 5,1,3,3,2 y comprobar entrada vacía.

## Comprobación

Con Kotlin 2.2 y JDK 21, abre PowerShell en una copia de la carpeta de esta unidad y compila únicamente sus archivos:

```powershell
kotlinc -jvm-target 21 InsercionBinaria.kt MainInsercionBinaria.kt -include-runtime -d "$env:TEMP\ct-kotlin-unit.jar"
java -jar "$env:TEMP\ct-kotlin-unit.jar"
```

Salida esperada:

```text
Insercion binaria: [1, 2, 3, 3, 5]
```

## Reto o precisión

Trazar una clave igual a otra y justificar la estabilidad.

Esta guía se consulta, no se mecanografía.
