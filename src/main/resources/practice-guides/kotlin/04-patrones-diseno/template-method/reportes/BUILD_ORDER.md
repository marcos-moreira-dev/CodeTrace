# Template Method — Kotlin 2.2

## Concepto

Un método final fija validación, encabezado, detalle y pie; subclases implementan los pasos variables. El cambio ocurre por herencia.

## Bottom-up

1. `Reportes.kt` — ProcesoReporte, ReporteTexto y ReporteCsv.
2. `MainTemplateMethod.kt` — Ejecutar ambos reportes con ventas y 15.

## Top-down

1. `MainTemplateMethod.kt` — Bosquejar el resultado: Ejecutar ambos reportes con ventas y 15.
2. `Reportes.kt` — ProcesoReporte, ReporteTexto y ReporteCsv.
3. `MainTemplateMethod.kt` — Completar el cliente y verificar.

El orden de escritura no es el orden de compilación. Los bosquejos pueden quedar incompletos hasta definir los colaboradores. No es necesario separar tipos internos en más archivos.

## Híbrido

1. Reconstruir el contrato mínimo de la unidad.
2. Completar las operaciones y verificar un ejemplo pequeño en una copia.
3. Completar el cliente original: Ejecutar ambos reportes con ventas y 15.

## Comprobación

Con Kotlin 2.2 y JDK 21, abre PowerShell en una copia de la carpeta de esta unidad y compila únicamente sus archivos:

```powershell
kotlinc -jvm-target 21 Reportes.kt MainTemplateMethod.kt -include-runtime -d "$env:TEMP\ct-kotlin-unit.jar"
java -jar "$env:TEMP\ct-kotlin-unit.jar"
```

Salida esperada:

```text
== ventas ==
Total: 15
titulo,total
ventas,15
```

## Reto o precisión

Contrastar con la política externa de Strategy.

Esta guía se consulta, no se mecanografía.
