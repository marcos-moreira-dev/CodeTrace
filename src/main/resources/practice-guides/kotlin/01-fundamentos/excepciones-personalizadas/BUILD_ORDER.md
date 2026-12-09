# Excepción de inventario — Kotlin 2.2

## Concepto

Un despacho debe conservar stock no negativo. StockInsuficiente es una excepción de dominio; require valida entradas. Kotlin no exige capturar excepciones checked.

## Bottom-up

1. `Inventario.kt` — StockInsuficiente, Inventario, despachar y disponible.
2. `MainExcepciones.kt` — Despachar 2 de 5, rechazar 8 y comprobar saldo 3.

## Top-down

1. `MainExcepciones.kt` — Bosquejar el resultado: Despachar 2 de 5, rechazar 8 y comprobar saldo 3.
2. `Inventario.kt` — StockInsuficiente, Inventario, despachar y disponible.
3. `MainExcepciones.kt` — Completar el cliente y verificar.

El orden de escritura no es el orden de compilación. Los bosquejos pueden quedar incompletos hasta definir los colaboradores. No es necesario separar tipos internos en más archivos.

## Híbrido

1. Reconstruir el contrato mínimo de la unidad.
2. Completar las operaciones y verificar un ejemplo pequeño en una copia.
3. Completar el cliente original: Despachar 2 de 5, rechazar 8 y comprobar saldo 3.

## Comprobación

Con Kotlin 2.2 y JDK 21, abre PowerShell en una copia de la carpeta de esta unidad y compila únicamente sus archivos:

```powershell
kotlinc -jvm-target 21 Inventario.kt MainExcepciones.kt -include-runtime -d "$env:TEMP\ct-kotlin-unit.jar"
java -jar "$env:TEMP\ct-kotlin-unit.jar"
```

Salida esperada:

```text
Pedido=8, disponible=3
```

## Reto o precisión

Probar una cantidad cero y verificar que el saldo no cambia.

Esta guía se consulta, no se mecanografía.
