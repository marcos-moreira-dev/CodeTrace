# Observer — Kotlin 2.2

## Concepto

El emisor conserva el valor y notifica listeners síncronamente mediante una fun interface. No implementa desuscripción ni concurrencia.

## Bottom-up

1. `Observador.kt` — Escucha, Observador, suscribir y actualizar.
2. `MainObservador.kt` — Suscribir vista y log; actualizar a 42 y comprobar ambas notificaciones.

## Top-down

1. `MainObservador.kt` — Bosquejar el resultado: Suscribir vista y log; actualizar a 42 y comprobar ambas notificaciones.
2. `Observador.kt` — Escucha, Observador, suscribir y actualizar.
3. `MainObservador.kt` — Completar el cliente y verificar.

El orden de escritura no es el orden de compilación. Los bosquejos pueden quedar incompletos hasta definir los colaboradores. No es necesario separar tipos internos en más archivos.

## Híbrido

1. Reconstruir el contrato mínimo de la unidad.
2. Completar las operaciones y verificar un ejemplo pequeño en una copia.
3. Completar el cliente original: Suscribir vista y log; actualizar a 42 y comprobar ambas notificaciones.

## Comprobación

Con Kotlin 2.2 y JDK 21, abre PowerShell en una copia de la carpeta de esta unidad y compila únicamente sus archivos:

```powershell
kotlinc -jvm-target 21 Observador.kt MainObservador.kt -include-runtime -d "$env:TEMP\ct-kotlin-unit.jar"
java -jar "$env:TEMP\ct-kotlin-unit.jar"
```

Salida esperada:

```text
[vista:42, log:42]
```

## Reto o precisión

Añadir otro listener y explicar qué cambia respecto al Observer de Python.

Esta guía se consulta, no se mecanografía.
