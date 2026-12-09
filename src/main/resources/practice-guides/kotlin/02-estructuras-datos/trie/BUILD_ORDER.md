# Trie — Kotlin 2.2

## Concepto

Un trie comparte prefijos por unidades Char UTF-16 y marca los finales de palabra. Un prefijo no necesariamente es palabra completa.

## Bottom-up

1. `Trie.kt` — Nodo con hijos y final, insertar, nodo, contiene y prefijo.
2. `MainTrie.kt` — Insertar casa y casco; verificar cas como prefijo, no palabra.

## Top-down

1. `MainTrie.kt` — Bosquejar el resultado: Insertar casa y casco; verificar cas como prefijo, no palabra.
2. `Trie.kt` — Nodo con hijos y final, insertar, nodo, contiene y prefijo.
3. `MainTrie.kt` — Completar el cliente y verificar.

El orden de escritura no es el orden de compilación. Los bosquejos pueden quedar incompletos hasta definir los colaboradores. No es necesario separar tipos internos en más archivos.

## Híbrido

1. Reconstruir el contrato mínimo de la unidad.
2. Completar las operaciones y verificar un ejemplo pequeño en una copia.
3. Completar el cliente original: Insertar casa y casco; verificar cas como prefijo, no palabra.

## Comprobación

Con Kotlin 2.2 y JDK 21, abre PowerShell en una copia de la carpeta de esta unidad y compila únicamente sus archivos:

```powershell
kotlinc -jvm-target 21 Trie.kt MainTrie.kt -include-runtime -d "$env:TEMP\ct-kotlin-unit.jar"
java -jar "$env:TEMP\ct-kotlin-unit.jar"
```

Salida esperada:

```text
Trie correcto
```

## Reto o precisión

Dibujar los nodos compartidos y las ramas.

Esta guía se consulta, no se mecanografía.
