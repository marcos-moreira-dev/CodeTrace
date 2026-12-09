# Composite — Kotlin 2.2

## Concepto

Archivo y Carpeta comparten bytes(). Una carpeta suma los tamaños recursivamente; solo se impiden ciclos directos. No se consulta el sistema de archivos real.

## Bottom-up

1. `Elementos.kt` — Elemento, Archivo, Carpeta, agregar y bytes.
2. `MainComposite.kt` — Construir proyecto/src y sumar 120,80,20.

## Top-down

1. `MainComposite.kt` — Bosquejar el resultado: Construir proyecto/src y sumar 120,80,20.
2. `Elementos.kt` — Elemento, Archivo, Carpeta, agregar y bytes.
3. `MainComposite.kt` — Completar el cliente y verificar.

El orden de escritura no es el orden de compilación. Los bosquejos pueden quedar incompletos hasta definir los colaboradores. No es necesario separar tipos internos en más archivos.

## Híbrido

1. Reconstruir el contrato mínimo de la unidad.
2. Completar las operaciones y verificar un ejemplo pequeño en una copia.
3. Completar el cliente original: Construir proyecto/src y sumar 120,80,20.

## Comprobación

Con Kotlin 2.2 y JDK 21, abre PowerShell en una copia de la carpeta de esta unidad y compila únicamente sus archivos:

```powershell
kotlinc -jvm-target 21 Elementos.kt MainComposite.kt -include-runtime -d "$env:TEMP\ct-kotlin-unit.jar"
java -jar "$env:TEMP\ct-kotlin-unit.jar"
```

Salida esperada:

```text
220
```

## Reto o precisión

Dibujar hojas y carpetas; explicar por qué se presupone aciclicidad.

Esta guía se consulta, no se mecanografía.
