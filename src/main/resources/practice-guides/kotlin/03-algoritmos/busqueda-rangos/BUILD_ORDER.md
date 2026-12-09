# Búsqueda de rangos — Kotlin 2.2

## Concepto

En un arreglo ascendente, lower encuentra el primer valor mayor o igual; upper el primero estrictamente mayor. El intervalo semiabierto describe repeticiones.

## Bottom-up

1. `LimitesOrdenados.kt` — LimitesOrdenados.lower y upper con intervalo [lo,hi).
2. `MainLimitesOrdenados.kt` — Buscar 3 y 4 en [1,3,3,3,5,9].

## Top-down

1. `MainLimitesOrdenados.kt` — Bosquejar el resultado: Buscar 3 y 4 en [1,3,3,3,5,9].
2. `LimitesOrdenados.kt` — LimitesOrdenados.lower y upper con intervalo [lo,hi).
3. `MainLimitesOrdenados.kt` — Completar el cliente y verificar.

El orden de escritura no es el orden de compilación. Los bosquejos pueden quedar incompletos hasta definir los colaboradores. No es necesario separar tipos internos en más archivos.

## Híbrido

1. Reconstruir el contrato mínimo de la unidad.
2. Completar las operaciones y verificar un ejemplo pequeño en una copia.
3. Completar el cliente original: Buscar 3 y 4 en [1,3,3,3,5,9].

## Comprobación

Con Kotlin 2.2 y JDK 21, abre PowerShell en una copia de la carpeta de esta unidad y compila únicamente sus archivos:

```powershell
kotlinc -jvm-target 21 LimitesOrdenados.kt MainLimitesOrdenados.kt -include-runtime -d "$env:TEMP\ct-kotlin-unit.jar"
java -jar "$env:TEMP\ct-kotlin-unit.jar"
```

Salida esperada:

```text
Valor 3: [1, 4)
Insertar 4 en indice: 4
```

## Reto o precisión

Probar arreglo vacío y una clave mayor que todos.

Esta guía se consulta, no se mecanografía.
