# Heap máximo — Kotlin 2.2

## Concepto

Cada padre es mayor o igual que sus hijos. La lista interna no está ordenada completamente. Insertar asciende y extraer hunde la nueva raíz.

## Bottom-up

1. `HeapMaximo.kt` — HeapMaximo, lista, insertar y extraer.
2. `MainHeapMaximo.kt` — Insertar 4,1,9,7,2 y extraer 9,7,4,2,1.

## Top-down

1. `MainHeapMaximo.kt` — Bosquejar el resultado: Insertar 4,1,9,7,2 y extraer 9,7,4,2,1.
2. `HeapMaximo.kt` — HeapMaximo, lista, insertar y extraer.
3. `MainHeapMaximo.kt` — Completar el cliente y verificar.

El orden de escritura no es el orden de compilación. Los bosquejos pueden quedar incompletos hasta definir los colaboradores. No es necesario separar tipos internos en más archivos.

## Híbrido

1. Reconstruir el contrato mínimo de la unidad.
2. Completar las operaciones y verificar un ejemplo pequeño en una copia.
3. Completar el cliente original: Insertar 4,1,9,7,2 y extraer 9,7,4,2,1.

## Comprobación

Con Kotlin 2.2 y JDK 21, abre PowerShell en una copia de la carpeta de esta unidad y compila únicamente sus archivos:

```powershell
kotlinc -jvm-target 21 HeapMaximo.kt MainHeapMaximo.kt -include-runtime -d "$env:TEMP\ct-kotlin-unit.jar"
java -jar "$env:TEMP\ct-kotlin-unit.jar"
```

Salida esperada:

```text
Max heap correcto
```

## Reto o precisión

Dibujar índices: el padre existe si i>0; los hijos deben estar dentro del tamaño.

Esta guía se consulta, no se mecanografía.
