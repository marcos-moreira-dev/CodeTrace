# Abstract Factory — Kotlin 2.2

## Concepto

Una fábrica produce dos representaciones del mismo tema. Las fun interface y lambdas son productos de texto, no controles gráficos reales.

## Bottom-up

1. `Familias.kt` — Boton, Dialogo, Fabrica, Claro y Oscuro.
2. `MainAbstractFactory.kt` — Invocar pantalla con ambas familias y comparar resultados.

## Top-down

1. `MainAbstractFactory.kt` — Bosquejar el resultado: Invocar pantalla con ambas familias y comparar resultados.
2. `Familias.kt` — Boton, Dialogo, Fabrica, Claro y Oscuro.
3. `MainAbstractFactory.kt` — Completar el cliente y verificar.

El orden de escritura no es el orden de compilación. Los bosquejos pueden quedar incompletos hasta definir los colaboradores. No es necesario separar tipos internos en más archivos.

## Híbrido

1. Reconstruir el contrato mínimo de la unidad.
2. Completar las operaciones y verificar un ejemplo pequeño en una copia.
3. Completar el cliente original: Invocar pantalla con ambas familias y comparar resultados.

## Comprobación

Con Kotlin 2.2 y JDK 21, abre PowerShell en una copia de la carpeta de esta unidad y compila únicamente sus archivos:

```powershell
kotlinc -jvm-target 21 Familias.kt MainAbstractFactory.kt -include-runtime -d "$env:TEMP\ct-kotlin-unit.jar"
java -jar "$env:TEMP\ct-kotlin-unit.jar"
```

Salida esperada:

```text
[ OK ] / Ventana clara
< OK > / Ventana oscura
```

## Reto o precisión

Añadir otra familia sin cambiar pantalla.

Esta guía se consulta, no se mecanografía.
