# Simple Factory — Kotlin 2.2

## Concepto

Un object centraliza la selección de Correo por tipo. No existe una jerarquía de creadores: es una fábrica simple, distinta de Factory Method.

## Bottom-up

1. `Factory.kt` — Mensaje, Correo y Factory.crear.
2. `MainFactory.kt` — Crear correo con Ejemplo de Kotlin y enviar.

## Top-down

1. `MainFactory.kt` — Bosquejar el resultado: Crear correo con Ejemplo de Kotlin y enviar.
2. `Factory.kt` — Mensaje, Correo y Factory.crear.
3. `MainFactory.kt` — Completar el cliente y verificar.

El orden de escritura no es el orden de compilación. Los bosquejos pueden quedar incompletos hasta definir los colaboradores. No es necesario separar tipos internos en más archivos.

## Híbrido

1. Reconstruir el contrato mínimo de la unidad.
2. Completar las operaciones y verificar un ejemplo pequeño en una copia.
3. Completar el cliente original: Crear correo con Ejemplo de Kotlin y enviar.

## Comprobación

Con Kotlin 2.2 y JDK 21, abre PowerShell en una copia de la carpeta de esta unidad y compila únicamente sus archivos:

```powershell
kotlinc -jvm-target 21 Factory.kt MainFactory.kt -include-runtime -d "$env:TEMP\ct-kotlin-unit.jar"
java -jar "$env:TEMP\ct-kotlin-unit.jar"
```

Salida esperada:

```text
Correo: Ejemplo de Kotlin
```

## Reto o precisión

Probar un tipo desconocido y comprobar el rechazo.

Esta guía se consulta, no se mecanografía.
