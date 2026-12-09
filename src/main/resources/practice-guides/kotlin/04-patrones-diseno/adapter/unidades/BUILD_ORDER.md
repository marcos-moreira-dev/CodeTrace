# Adapter — Kotlin 2.2

## Concepto

El contrato requiere Celsius y el proveedor legado devuelve Fahrenheit. Adaptador convierte por composición; la interfaz no ejecuta el cálculo.

## Bottom-up

1. `adapter_unidades.kt` — SensorCelsius, Legado y Adaptador.
2. `MainAdapter.kt` — Crear el adaptador, consultar leer y verificar 25.0.

## Top-down

1. `MainAdapter.kt` — Bosquejar el resultado: Crear el adaptador, consultar leer y verificar 25.0.
2. `adapter_unidades.kt` — SensorCelsius, Legado y Adaptador.
3. `MainAdapter.kt` — Completar el cliente y verificar.

El orden de escritura no es el orden de compilación. Los bosquejos pueden quedar incompletos hasta definir los colaboradores. No es necesario separar tipos internos en más archivos.

## Híbrido

1. Reconstruir el contrato mínimo de la unidad.
2. Completar las operaciones y verificar un ejemplo pequeño en una copia.
3. Completar el cliente original: Crear el adaptador, consultar leer y verificar 25.0.

## Comprobación

Con Kotlin 2.2 y JDK 21, abre PowerShell en una copia de la carpeta de esta unidad y compila únicamente sus archivos:

```powershell
kotlinc -jvm-target 21 adapter_unidades.kt MainAdapter.kt -include-runtime -d "$env:TEMP\ct-kotlin-unit.jar"
java -jar "$env:TEMP\ct-kotlin-unit.jar"
```

Salida esperada:

```text
Grados Celsius: 25.0
```

## Reto o precisión

Trazar la llamada al proveedor y el retorno convertido.

Esta guía se consulta, no se mecanografía.
