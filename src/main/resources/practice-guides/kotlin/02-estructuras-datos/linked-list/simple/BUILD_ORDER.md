# Lista simple — Kotlin 2.2

## Concepto

Insertar al inicio cambia la referencia primero. La API solo ofrece agregar, obtenerPrimero y cantidad, no un recorrido completo.

## Bottom-up

1. `ListaSimple.kt` — Nodo privado, primero, cantidad, agregar y obtenerPrimero.
2. `MainListaSimple.kt` — Agregar Matemática y Estructuras; verificar cabeza y contador.

## Top-down

1. `MainListaSimple.kt` — Bosquejar el resultado: Agregar Matemática y Estructuras; verificar cabeza y contador.
2. `ListaSimple.kt` — Nodo privado, primero, cantidad, agregar y obtenerPrimero.
3. `MainListaSimple.kt` — Completar el cliente y verificar.

El orden de escritura no es el orden de compilación. Los bosquejos pueden quedar incompletos hasta definir los colaboradores. No es necesario separar tipos internos en más archivos.

## Híbrido

1. Reconstruir el contrato mínimo de la unidad.
2. Completar las operaciones y verificar un ejemplo pequeño en una copia.
3. Completar el cliente original: Agregar Matemática y Estructuras; verificar cabeza y contador.

## Comprobación

Con Kotlin 2.2 y JDK 21, abre PowerShell en una copia de la carpeta de esta unidad y compila únicamente sus archivos:

```powershell
kotlinc -jvm-target 21 ListaSimple.kt MainListaSimple.kt -include-runtime -d "$env:TEMP\ct-kotlin-unit.jar"
java -jar "$env:TEMP\ct-kotlin-unit.jar"
```

Salida esperada:

```text
Primero: Estructuras
```

## Reto o precisión

Dibujar los enlaces de las dos inserciones.

Esta guía se consulta, no se mecanografía.
