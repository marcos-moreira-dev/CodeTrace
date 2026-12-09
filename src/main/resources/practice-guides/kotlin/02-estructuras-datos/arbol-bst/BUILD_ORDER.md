# Árbol binario de búsqueda — Kotlin 2.2

## Concepto

El comparador define el orden de T y las claves equivalentes no se duplican. No hay rotaciones ni método público de búsqueda; la altura puede crecer linealmente.

## Bottom-up

1. `ArbolBST.kt` — Nodo genérico, Comparator, insertar e inorden.
2. `MainArbolBST.kt` — Insertar 8,3,10,1,6,4,7 y comprobar recorrido.

## Top-down

1. `MainArbolBST.kt` — Bosquejar el resultado: Insertar 8,3,10,1,6,4,7 y comprobar recorrido.
2. `ArbolBST.kt` — Nodo genérico, Comparator, insertar e inorden.
3. `MainArbolBST.kt` — Completar el cliente y verificar.

El orden de escritura no es el orden de compilación. Los bosquejos pueden quedar incompletos hasta definir los colaboradores. No es necesario separar tipos internos en más archivos.

## Híbrido

1. Reconstruir el contrato mínimo de la unidad.
2. Completar las operaciones y verificar un ejemplo pequeño en una copia.
3. Completar el cliente original: Insertar 8,3,10,1,6,4,7 y comprobar recorrido.

## Comprobación

Con Kotlin 2.2 y JDK 21, abre PowerShell en una copia de la carpeta de esta unidad y compila únicamente sus archivos:

```powershell
kotlinc -jvm-target 21 ArbolBST.kt MainArbolBST.kt -include-runtime -d "$env:TEMP\ct-kotlin-unit.jar"
java -jar "$env:TEMP\ct-kotlin-unit.jar"
```

Salida esperada:

```text
Inorden: [1, 3, 4, 6, 7, 8, 10]
```

## Reto o precisión

Comparar la forma con AVL al insertar datos ascendentes.

Esta guía se consulta, no se mecanografía.
