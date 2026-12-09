# Pila LIFO — Kotlin 2.2

## Concepto

La última entrada sale primero. Se usa ArrayDeque y no se reinventan nodos.

## Bottom-up

1. `Pila.kt` — Pila genérica, apilar, desapilar y cantidad.
2. `MainPila.kt` — Apilar A,B,C; extraer C,B y comprobar una entrada restante.

## Top-down

1. `MainPila.kt` — Bosquejar el resultado: Apilar A,B,C; extraer C,B y comprobar una entrada restante.
2. `Pila.kt` — Pila genérica, apilar, desapilar y cantidad.
3. `MainPila.kt` — Completar el cliente y verificar.

El orden de escritura no es el orden de compilación. Los bosquejos pueden quedar incompletos hasta definir los colaboradores. No es necesario separar tipos internos en más archivos.

## Híbrido

1. Reconstruir el contrato mínimo de la unidad.
2. Completar las operaciones y verificar un ejemplo pequeño en una copia.
3. Completar el cliente original: Apilar A,B,C; extraer C,B y comprobar una entrada restante.

## Comprobación

Con Kotlin 2.2 y JDK 21, abre PowerShell en una copia de la carpeta de esta unidad y compila únicamente sus archivos:

```powershell
kotlinc -jvm-target 21 Pila.kt MainPila.kt -include-runtime -d "$env:TEMP\ct-kotlin-unit.jar"
java -jar "$env:TEMP\ct-kotlin-unit.jar"
```

Salida esperada:

```text
Pila LIFO verificada
```

## Reto o precisión

Retirar A y comprobar la excepción al extraer de nuevo.

Esta guía se consulta, no se mecanografía.
