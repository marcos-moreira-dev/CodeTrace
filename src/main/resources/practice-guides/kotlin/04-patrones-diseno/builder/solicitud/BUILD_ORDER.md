# Builder — Kotlin 2.2

## Concepto

El builder reúne datos y valida al construir. La data class usa val y una copia de la lista de cabeceras; no garantiza inmutabilidad profunda ni realiza HTTP.

## Bottom-up

1. `Solicitud.kt` — Solicitud, SolicitudBuilder, apply y construir.
2. `MainBuilder.kt` — Construir POST /facturas con una cabecera.

## Top-down

1. `MainBuilder.kt` — Bosquejar el resultado: Construir POST /facturas con una cabecera.
2. `Solicitud.kt` — Solicitud, SolicitudBuilder, apply y construir.
3. `MainBuilder.kt` — Completar el cliente y verificar.

El orden de escritura no es el orden de compilación. Los bosquejos pueden quedar incompletos hasta definir los colaboradores. No es necesario separar tipos internos en más archivos.

## Híbrido

1. Reconstruir el contrato mínimo de la unidad.
2. Completar las operaciones y verificar un ejemplo pequeño en una copia.
3. Completar el cliente original: Construir POST /facturas con una cabecera.

## Comprobación

Con Kotlin 2.2 y JDK 21, abre PowerShell en una copia de la carpeta de esta unidad y compila únicamente sus archivos:

```powershell
kotlinc -jvm-target 21 Solicitud.kt MainBuilder.kt -include-runtime -d "$env:TEMP\ct-kotlin-unit.jar"
java -jar "$env:TEMP\ct-kotlin-unit.jar"
```

Salida esperada:

```text
POST /facturas (1 cabecera)
```

## Reto o precisión

Probar una ruta inválida; comparar con argumentos nombrados.

Esta guía se consulta, no se mecanografía.
