# Decorator — Kotlin 2.2

## Concepto

Prefijo envuelve otro Notificador y conserva enviar. El comportamiento se agrega por composición.

## Bottom-up

1. `decorator_notificaciones.kt` — Notificador, Consola y Prefijo.
2. `MainDecorator.kt` — Envolver Consola con [INFO] y enviar un pedido despachado.

## Top-down

1. `MainDecorator.kt` — Bosquejar el resultado: Envolver Consola con [INFO] y enviar un pedido despachado.
2. `decorator_notificaciones.kt` — Notificador, Consola y Prefijo.
3. `MainDecorator.kt` — Completar el cliente y verificar.

El orden de escritura no es el orden de compilación. Los bosquejos pueden quedar incompletos hasta definir los colaboradores. No es necesario separar tipos internos en más archivos.

## Híbrido

1. Reconstruir el contrato mínimo de la unidad.
2. Completar las operaciones y verificar un ejemplo pequeño en una copia.
3. Completar el cliente original: Envolver Consola con [INFO] y enviar un pedido despachado.

## Comprobación

Con Kotlin 2.2 y JDK 21, abre PowerShell en una copia de la carpeta de esta unidad y compila únicamente sus archivos:

```powershell
kotlinc -jvm-target 21 decorator_notificaciones.kt MainDecorator.kt -include-runtime -d "$env:TEMP\ct-kotlin-unit.jar"
java -jar "$env:TEMP\ct-kotlin-unit.jar"
```

Salida esperada:

```text
Mensaje: [INFO] Pedido despachado
```

## Reto o precisión

Encadenar dos decoradores y predecir el orden.

Esta guía se consulta, no se mecanografía.
