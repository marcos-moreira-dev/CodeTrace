# Representación de grafos — Kotlin 2.2

## Concepto

Un mapa de mapas conserva un peso por pareja dirigida y permite vértices aislados. Rechaza lazos y pesos no finitos; no exige pesos no negativos.

## Bottom-up

1. `Grafo.kt` — Grafo, vertice, conectar, vecinos y vertices.
2. `MainGrafo.kt` — Construir la red de tres ciudades y comprobar dos vecinos desde GYE y ninguno desde CUE.

## Top-down

1. `MainGrafo.kt` — Bosquejar el resultado: Construir la red de tres ciudades y comprobar dos vecinos desde GYE y ninguno desde CUE.
2. `Grafo.kt` — Grafo, vertice, conectar, vecinos y vertices.
3. `MainGrafo.kt` — Completar el cliente y verificar.

El orden de escritura no es el orden de compilación. Los bosquejos pueden quedar incompletos hasta definir los colaboradores. No es necesario separar tipos internos en más archivos.

## Híbrido

1. Reconstruir el contrato mínimo de la unidad.
2. Completar las operaciones y verificar un ejemplo pequeño en una copia.
3. Completar el cliente original: Construir la red de tres ciudades y comprobar dos vecinos desde GYE y ninguno desde CUE.

## Comprobación

Con Kotlin 2.2 y JDK 21, abre PowerShell en una copia de la carpeta de esta unidad y compila únicamente sus archivos:

```powershell
kotlinc -jvm-target 21 Grafo.kt MainGrafo.kt -include-runtime -d "$env:TEMP\ct-kotlin-unit.jar"
java -jar "$env:TEMP\ct-kotlin-unit.jar"
```

Salida esperada:

```text
Desde Guayaquil: {UIO=12.0, CUE=18.0}
```

## Reto o precisión

Repetir una pareja con otro peso y observar la actualización.

Esta guía se consulta, no se mecanografía.
