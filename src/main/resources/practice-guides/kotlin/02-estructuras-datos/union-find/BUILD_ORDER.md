# Union-Find — Kotlin 2.2

## Concepto

La DSU mantiene componentes disjuntas con compresión de caminos y unión por tamaño. No guarda una ruta real entre elementos.

## Bottom-up

1. `UnionFind.kt` — Padres, tamaños, raiz, unir, conectados y componentes.
2. `MainUnionFind.kt` — Unir 0-1 y 1-2 en cinco elementos; repetir 0-2 y verificar tres componentes.

## Top-down

1. `MainUnionFind.kt` — Bosquejar el resultado: Unir 0-1 y 1-2 en cinco elementos; repetir 0-2 y verificar tres componentes.
2. `UnionFind.kt` — Padres, tamaños, raiz, unir, conectados y componentes.
3. `MainUnionFind.kt` — Completar el cliente y verificar.

El orden de escritura no es el orden de compilación. Los bosquejos pueden quedar incompletos hasta definir los colaboradores. No es necesario separar tipos internos en más archivos.

## Híbrido

1. Reconstruir el contrato mínimo de la unidad.
2. Completar las operaciones y verificar un ejemplo pequeño en una copia.
3. Completar el cliente original: Unir 0-1 y 1-2 en cinco elementos; repetir 0-2 y verificar tres componentes.

## Comprobación

Con Kotlin 2.2 y JDK 21, abre PowerShell en una copia de la carpeta de esta unidad y compila únicamente sus archivos:

```powershell
kotlinc -jvm-target 21 UnionFind.kt MainUnionFind.kt -include-runtime -d "$env:TEMP\ct-kotlin-unit.jar"
java -jar "$env:TEMP\ct-kotlin-unit.jar"
```

Salida esperada:

```text
Componentes: 3
```

## Reto o precisión

Trazar representantes y distinguirlos de aristas de un grafo.

Esta guía se consulta, no se mecanografía.
