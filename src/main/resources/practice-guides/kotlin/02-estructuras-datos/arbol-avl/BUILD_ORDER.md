# Árbol AVL — Kotlin 2.2

## Concepto

El factor de balance es altura izquierda menos derecha. Las rotaciones restauran su rango de -1 a 1. Se implementan inserción y recorrido, no búsqueda pública.

## Bottom-up

1. `ArbolAVL.kt` — Nodo privado, cálculo de altura, rotaciones, insertar, inorden y validar.
2. `MainArbolAVL.kt` — Insertar 1..15 y comprobar recorrido ascendente y altura.

## Top-down

1. `MainArbolAVL.kt` — Bosquejar el resultado: Insertar 1..15 y comprobar recorrido ascendente y altura.
2. `ArbolAVL.kt` — Nodo privado, cálculo de altura, rotaciones, insertar, inorden y validar.
3. `MainArbolAVL.kt` — Completar el cliente y verificar.

El orden de escritura no es el orden de compilación. Los bosquejos pueden quedar incompletos hasta definir los colaboradores. No es necesario separar tipos internos en más archivos.

## Híbrido

1. Reconstruir el contrato mínimo de la unidad.
2. Completar las operaciones y verificar un ejemplo pequeño en una copia.
3. Completar el cliente original: Insertar 1..15 y comprobar recorrido ascendente y altura.

## Comprobación

Con Kotlin 2.2 y JDK 21, abre PowerShell en una copia de la carpeta de esta unidad y compila únicamente sus archivos:

```powershell
kotlinc -jvm-target 21 ArbolAVL.kt MainArbolAVL.kt -include-runtime -d "$env:TEMP\ct-kotlin-unit.jar"
java -jar "$env:TEMP\ct-kotlin-unit.jar"
```

Salida esperada:

```text
Altura AVL: 4
```

## Reto o precisión

Trazar inserción de 1, 2, 3; identificar la rotación.

Esta guía se consulta, no se mecanografía.
