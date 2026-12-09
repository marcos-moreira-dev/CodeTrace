# Grafo ponderado — Kotlin 2.2

## Concepto

La lista de adyacencia guarda aristas dirigidas con peso finito. Puede guardar varias aristas al mismo destino; no calcula rutas ni crea inversas automáticamente.

## Bottom-up

1. `GrafoPonderado.kt` — Arista y GrafoPonderado, conectar y vecinos.
2. `MainGrafoPonderado.kt` — Conectar GYE→UIO 12.0, GYE→CUE 18.0, UIO→CUE 8.0; comprobar CUE sin salidas.

## Top-down

1. `MainGrafoPonderado.kt` — Bosquejar el resultado: Conectar GYE→UIO 12.0, GYE→CUE 18.0, UIO→CUE 8.0; comprobar CUE sin salidas.
2. `GrafoPonderado.kt` — Arista y GrafoPonderado, conectar y vecinos.
3. `MainGrafoPonderado.kt` — Completar el cliente y verificar.

El orden de escritura no es el orden de compilación. Los bosquejos pueden quedar incompletos hasta definir los colaboradores. No es necesario separar tipos internos en más archivos.

## Híbrido

1. Reconstruir el contrato mínimo de la unidad.
2. Completar las operaciones y verificar un ejemplo pequeño en una copia.
3. Completar el cliente original: Conectar GYE→UIO 12.0, GYE→CUE 18.0, UIO→CUE 8.0; comprobar CUE sin salidas.

## Comprobación

Con Kotlin 2.2 y JDK 21, abre PowerShell en una copia de la carpeta de esta unidad y compila únicamente sus archivos:

```powershell
kotlinc -jvm-target 21 GrafoPonderado.kt MainGrafoPonderado.kt -include-runtime -d "$env:TEMP\ct-kotlin-unit.jar"
java -jar "$env:TEMP\ct-kotlin-unit.jar"
```

Salida esperada:

```text
[Arista(destino=UIO, peso=12.0), Arista(destino=CUE, peso=18.0)]
```

## Reto o precisión

Comparar con Grafo.kt, que usa mapas y reemplaza el peso al repetir una pareja.

Esta guía se consulta, no se mecanografía.
