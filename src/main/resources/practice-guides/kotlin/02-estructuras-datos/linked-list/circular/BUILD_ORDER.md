# Lista circular simple — Kotlin 2.2

## Concepto

El último enlaza con el primero. Rotar cambia el último sin mover nodos; el recorrido usa cantidad y no termina por null.

## Bottom-up

1. `ListaCircular.kt` — Nodo, agregar, rotar y valores.
2. `MainListaCircular.kt` — Agregar Ana, Luis y Mia, rotar una vez.

## Top-down

1. `MainListaCircular.kt` — Bosquejar el resultado: Agregar Ana, Luis y Mia, rotar una vez.
2. `ListaCircular.kt` — Nodo, agregar, rotar y valores.
3. `MainListaCircular.kt` — Completar el cliente y verificar.

El orden de escritura no es el orden de compilación. Los bosquejos pueden quedar incompletos hasta definir los colaboradores. No es necesario separar tipos internos en más archivos.

## Híbrido

1. Reconstruir el contrato mínimo de la unidad.
2. Completar las operaciones y verificar un ejemplo pequeño en una copia.
3. Completar el cliente original: Agregar Ana, Luis y Mia, rotar una vez.

## Comprobación

Con Kotlin 2.2 y JDK 21, abre PowerShell en una copia de la carpeta de esta unidad y compila únicamente sus archivos:

```powershell
kotlinc -jvm-target 21 ListaCircular.kt MainListaCircular.kt -include-runtime -d "$env:TEMP\ct-kotlin-unit.jar"
java -jar "$env:TEMP\ct-kotlin-unit.jar"
```

Salida esperada:

```text
[Luis, Mia, Ana]
```

## Reto o precisión

Dibujar el caso de un solo nodo enlazado consigo mismo.

Esta guía se consulta, no se mecanografía.
