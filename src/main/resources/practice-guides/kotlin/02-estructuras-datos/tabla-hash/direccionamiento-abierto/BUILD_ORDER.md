# Hash abierto — Kotlin 2.2

## Concepto

El sondeo lineal ocupa celdas de capacidad fija. Actualizar una clave no incrementa cantidad; no se implementan borrados ni redimensionamiento.

## Bottom-up

1. `HashAbierto.kt` — HashAbierto, floorMod, poner y buscar.
2. `MainHashAbierto.kt` — Insertar A,B, actualizar A y buscar Z; intentar añadir C a la tabla llena.

## Top-down

1. `MainHashAbierto.kt` — Bosquejar el resultado: Insertar A,B, actualizar A y buscar Z; intentar añadir C a la tabla llena.
2. `HashAbierto.kt` — HashAbierto, floorMod, poner y buscar.
3. `MainHashAbierto.kt` — Completar el cliente y verificar.

El orden de escritura no es el orden de compilación. Los bosquejos pueden quedar incompletos hasta definir los colaboradores. No es necesario separar tipos internos en más archivos.

## Híbrido

1. Reconstruir el contrato mínimo de la unidad.
2. Completar las operaciones y verificar un ejemplo pequeño en una copia.
3. Completar el cliente original: Insertar A,B, actualizar A y buscar Z; intentar añadir C a la tabla llena.

## Comprobación

Con Kotlin 2.2 y JDK 21, abre PowerShell en una copia de la carpeta de esta unidad y compila únicamente sus archivos:

```powershell
kotlinc -jvm-target 21 HashAbierto.kt MainHashAbierto.kt -include-runtime -d "$env:TEMP\ct-kotlin-unit.jar"
java -jar "$env:TEMP\ct-kotlin-unit.jar"
```

Salida esperada:

```text
Hash lleno controlado
```

## Reto o precisión

Limitación de la prueba original: error("Debió fallar") y la saturación lanzan IllegalStateException y el mismo catch captura ambas. En una copia, comprobar de forma inequívoca que poner rechaza C y que cantidad sigue siendo 2.

Esta guía se consulta, no se mecanografía.
