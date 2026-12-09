# Lista doble — Kotlin 2.2

## Concepto

Los dos enlaces permiten recorrer en ambos sentidos y eliminar al final en tiempo constante. El ejemplo no inserta al principio.

## Bottom-up

1. `ListaDoble.kt` — Nodo, agregarFinal, quitarFinal, adelante y atras.
2. `MainListaDoble.kt` — Agregar A,B,C, comprobar ambas direcciones y retirar C.

## Top-down

1. `MainListaDoble.kt` — Bosquejar el resultado: Agregar A,B,C, comprobar ambas direcciones y retirar C.
2. `ListaDoble.kt` — Nodo, agregarFinal, quitarFinal, adelante y atras.
3. `MainListaDoble.kt` — Completar el cliente y verificar.

El orden de escritura no es el orden de compilación. Los bosquejos pueden quedar incompletos hasta definir los colaboradores. No es necesario separar tipos internos en más archivos.

## Híbrido

1. Reconstruir el contrato mínimo de la unidad.
2. Completar las operaciones y verificar un ejemplo pequeño en una copia.
3. Completar el cliente original: Agregar A,B,C, comprobar ambas direcciones y retirar C.

## Comprobación

Con Kotlin 2.2 y JDK 21, abre PowerShell en una copia de la carpeta de esta unidad y compila únicamente sus archivos:

```powershell
kotlinc -jvm-target 21 ListaDoble.kt MainListaDoble.kt -include-runtime -d "$env:TEMP\ct-kotlin-unit.jar"
java -jar "$env:TEMP\ct-kotlin-unit.jar"
```

Salida esperada:

```text
[A, B]
```

## Reto o precisión

Vaciar y volver a agregar para verificar los extremos.

Esta guía se consulta, no se mecanografía.
