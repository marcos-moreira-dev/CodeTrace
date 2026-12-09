# Cola circular — Kotlin 2.2

## Concepto

Una cola FIFO de capacidad fija conserva inicio, siguiente y cantidad. Los índices avanzan módulo capacidad, sin mover el arreglo.

## Bottom-up

1. `ColaCircular.kt` — IntArray, validación de capacidad, encolar y desencolar.
2. `MainColaCircular.kt` — Llenar capacidad 3 con 10,20,30; retirar 10, insertar 40 y verificar 20,30,40.

## Top-down

1. `MainColaCircular.kt` — Bosquejar el resultado: Llenar capacidad 3 con 10,20,30; retirar 10, insertar 40 y verificar 20,30,40.
2. `ColaCircular.kt` — IntArray, validación de capacidad, encolar y desencolar.
3. `MainColaCircular.kt` — Completar el cliente y verificar.

El orden de escritura no es el orden de compilación. Los bosquejos pueden quedar incompletos hasta definir los colaboradores. No es necesario separar tipos internos en más archivos.

## Híbrido

1. Reconstruir el contrato mínimo de la unidad.
2. Completar las operaciones y verificar un ejemplo pequeño en una copia.
3. Completar el cliente original: Llenar capacidad 3 con 10,20,30; retirar 10, insertar 40 y verificar 20,30,40.

## Comprobación

Con Kotlin 2.2 y JDK 21, abre PowerShell en una copia de la carpeta de esta unidad y compila únicamente sus archivos:

```powershell
kotlinc -jvm-target 21 ColaCircular.kt MainColaCircular.kt -include-runtime -d "$env:TEMP\ct-kotlin-unit.jar"
java -jar "$env:TEMP\ct-kotlin-unit.jar"
```

Salida esperada:

```text
Cola circular FIFO verificada
```

## Reto o precisión

Dibujar los índices tras cada operación y probar llena y vacía.

Esta guía se consulta, no se mecanografía.
