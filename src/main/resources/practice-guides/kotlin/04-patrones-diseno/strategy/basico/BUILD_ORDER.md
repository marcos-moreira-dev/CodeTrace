# Strategy — Kotlin 2.2

## Concepto

El contexto delega el cálculo a una fun interface. Valida total no negativo; no valida el resultado de la estrategia ni implementa un cálculo fiscal.

## Bottom-up

1. `Strategy.kt` — Descuento y Strategy.calcular.
2. `MainStrategy.kt` — Comparar normal y fidelidad sobre 100.0.

## Top-down

1. `MainStrategy.kt` — Bosquejar el resultado: Comparar normal y fidelidad sobre 100.0.
2. `Strategy.kt` — Descuento y Strategy.calcular.
3. `MainStrategy.kt` — Completar el cliente y verificar.

El orden de escritura no es el orden de compilación. Los bosquejos pueden quedar incompletos hasta definir los colaboradores. No es necesario separar tipos internos en más archivos.

## Híbrido

1. Reconstruir el contrato mínimo de la unidad.
2. Completar las operaciones y verificar un ejemplo pequeño en una copia.
3. Completar el cliente original: Comparar normal y fidelidad sobre 100.0.

## Comprobación

Con Kotlin 2.2 y JDK 21, abre PowerShell en una copia de la carpeta de esta unidad y compila únicamente sus archivos:

```powershell
kotlinc -jvm-target 21 Strategy.kt MainStrategy.kt -include-runtime -d "$env:TEMP\ct-kotlin-unit.jar"
java -jar "$env:TEMP\ct-kotlin-unit.jar"
```

Salida esperada:

```text
Total normal: 100.0
Total fidelidad: 90.0
```

## Reto o precisión

Añadir otra lambda sin modificar calcular.

Esta guía se consulta, no se mecanografía.
