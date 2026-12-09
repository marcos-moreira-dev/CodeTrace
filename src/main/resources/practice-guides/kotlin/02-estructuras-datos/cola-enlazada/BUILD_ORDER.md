# Cola enlazada — Kotlin 2.2

## Concepto

Los nodos se crean dinámicamente; primero y ultimo permiten operaciones FIFO constantes. Al retirar el último nodo ambos extremos vuelven a null.

## Bottom-up

1. `ColaEnlazada.kt` — Nodo genérico, encolar, desencolar y contador.
2. `MainColaEnlazada.kt` — Encolar A y B, vaciar, insertar C y vaciar de nuevo.

## Top-down

1. `MainColaEnlazada.kt` — Bosquejar el resultado: Encolar A y B, vaciar, insertar C y vaciar de nuevo.
2. `ColaEnlazada.kt` — Nodo genérico, encolar, desencolar y contador.
3. `MainColaEnlazada.kt` — Completar el cliente y verificar.

El orden de escritura no es el orden de compilación. Los bosquejos pueden quedar incompletos hasta definir los colaboradores. No es necesario separar tipos internos en más archivos.

## Híbrido

1. Reconstruir el contrato mínimo de la unidad.
2. Completar las operaciones y verificar un ejemplo pequeño en una copia.
3. Completar el cliente original: Encolar A y B, vaciar, insertar C y vaciar de nuevo.

## Comprobación

Con Kotlin 2.2 y JDK 21, abre PowerShell en una copia de la carpeta de esta unidad y compila únicamente sus archivos:

```powershell
kotlinc -jvm-target 21 ColaEnlazada.kt MainColaEnlazada.kt -include-runtime -d "$env:TEMP\ct-kotlin-unit.jar"
java -jar "$env:TEMP\ct-kotlin-unit.jar"
```

Salida esperada:

```text
FIFO por nodos correcta
```

## Reto o precisión

Comprobar el error de extracción de una cola vacía.

Esta guía se consulta, no se mecanografía.
