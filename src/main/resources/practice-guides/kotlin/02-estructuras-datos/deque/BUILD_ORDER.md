# Deque — Kotlin 2.2

## Concepto

Una cola de doble extremo permite operar por ambos lados. El ejercicio envuelve ArrayDeque de Kotlin y no construye nodos manuales.

## Bottom-up

1. `DequeCurso.kt` — DequeCurso y las cuatro operaciones insertar/quitar por ambos extremos.
2. `MainDeque.kt` — Insertar B, A por delante y C por detrás; retirar A,C,B.

## Top-down

1. `MainDeque.kt` — Bosquejar el resultado: Insertar B, A por delante y C por detrás; retirar A,C,B.
2. `DequeCurso.kt` — DequeCurso y las cuatro operaciones insertar/quitar por ambos extremos.
3. `MainDeque.kt` — Completar el cliente y verificar.

El orden de escritura no es el orden de compilación. Los bosquejos pueden quedar incompletos hasta definir los colaboradores. No es necesario separar tipos internos en más archivos.

## Híbrido

1. Reconstruir el contrato mínimo de la unidad.
2. Completar las operaciones y verificar un ejemplo pequeño en una copia.
3. Completar el cliente original: Insertar B, A por delante y C por detrás; retirar A,C,B.

## Comprobación

Con Kotlin 2.2 y JDK 21, abre PowerShell en una copia de la carpeta de esta unidad y compila únicamente sus archivos:

```powershell
kotlinc -jvm-target 21 DequeCurso.kt MainDeque.kt -include-runtime -d "$env:TEMP\ct-kotlin-unit.jar"
java -jar "$env:TEMP\ct-kotlin-unit.jar"
```

Salida esperada:

```text
Deque verificado
```

## Reto o precisión

Identificar qué secuencia de operaciones se comporta como FIFO o LIFO.

Esta guía se consulta, no se mecanografía.
