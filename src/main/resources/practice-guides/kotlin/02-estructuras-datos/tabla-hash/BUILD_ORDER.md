# Hash encadenado — Kotlin 2.2

## Concepto

Cada cubeta contiene pares y las colisiones se resuelven comparando claves originales. No hay redimensionamiento; el costo esperado depende de la distribución.

## Bottom-up

1. `TablaHash.kt` — TablaHash genérica, indice, poner y obtener.
2. `MainTablaHash.kt` — Insertar A,B, actualizar A y buscar una clave ausente.

## Top-down

1. `MainTablaHash.kt` — Bosquejar el resultado: Insertar A,B, actualizar A y buscar una clave ausente.
2. `TablaHash.kt` — TablaHash genérica, indice, poner y obtener.
3. `MainTablaHash.kt` — Completar el cliente y verificar.

El orden de escritura no es el orden de compilación. Los bosquejos pueden quedar incompletos hasta definir los colaboradores. No es necesario separar tipos internos en más archivos.

## Híbrido

1. Reconstruir el contrato mínimo de la unidad.
2. Completar las operaciones y verificar un ejemplo pequeño en una copia.
3. Completar el cliente original: Insertar A,B, actualizar A y buscar una clave ausente.

## Comprobación

Con Kotlin 2.2 y JDK 21, abre PowerShell en una copia de la carpeta de esta unidad y compila únicamente sus archivos:

```powershell
kotlinc -jvm-target 21 TablaHash.kt MainTablaHash.kt -include-runtime -d "$env:TEMP\ct-kotlin-unit.jar"
java -jar "$env:TEMP\ct-kotlin-unit.jar"
```

Salida esperada:

```text
Tabla hash: A=3
```

## Reto o precisión

Usar FB y Ea para demostrar una colisión efectiva de hashCode; A y B no colisionan módulo 2.

Esta guía se consulta, no se mecanografía.
