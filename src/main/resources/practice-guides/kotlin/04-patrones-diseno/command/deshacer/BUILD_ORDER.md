# Command — Kotlin 2.2

## Concepto

El objeto comando conserva el estado anterior del editor. El historial LIFO está en el cliente, no en el receptor.

## Bottom-up

1. `Comandos.kt` — Comando, Editor y AgregarTexto.
2. `MainCommand.kt` — Agregar Hola y mundo; deshacer el último comando.

## Top-down

1. `MainCommand.kt` — Bosquejar el resultado: Agregar Hola y mundo; deshacer el último comando.
2. `Comandos.kt` — Comando, Editor y AgregarTexto.
3. `MainCommand.kt` — Completar el cliente y verificar.

El orden de escritura no es el orden de compilación. Los bosquejos pueden quedar incompletos hasta definir los colaboradores. No es necesario separar tipos internos en más archivos.

## Híbrido

1. Reconstruir el contrato mínimo de la unidad.
2. Completar las operaciones y verificar un ejemplo pequeño en una copia.
3. Completar el cliente original: Agregar Hola y mundo; deshacer el último comando.

## Comprobación

Con Kotlin 2.2 y JDK 21, abre PowerShell en una copia de la carpeta de esta unidad y compila únicamente sus archivos:

```powershell
kotlinc -jvm-target 21 Comandos.kt MainCommand.kt -include-runtime -d "$env:TEMP\ct-kotlin-unit.jar"
java -jar "$env:TEMP\ct-kotlin-unit.jar"
```

Salida esperada:

```text
Hola
```

## Reto o precisión

Deshacer el restante y comprobar el texto vacío.

Esta guía se consulta, no se mecanografía.
