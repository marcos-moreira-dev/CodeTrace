# Lista doble circular — Kotlin 2.2

## Concepto

Anterior y siguiente cierran el anillo. El recorrido se limita a cantidad; la dirección inversa parte del último.

## Bottom-up

1. `ListaDobleCircular.kt` — Nodo con previo y siguiente, agregar y valores.
2. `MainListaDobleCircular.kt` — Agregar 2,3,5, comprobar ambos recorridos.

## Top-down

1. `MainListaDobleCircular.kt` — Bosquejar el resultado: Agregar 2,3,5, comprobar ambos recorridos.
2. `ListaDobleCircular.kt` — Nodo con previo y siguiente, agregar y valores.
3. `MainListaDobleCircular.kt` — Completar el cliente y verificar.

El orden de escritura no es el orden de compilación. Los bosquejos pueden quedar incompletos hasta definir los colaboradores. No es necesario separar tipos internos en más archivos.

## Híbrido

1. Reconstruir el contrato mínimo de la unidad.
2. Completar las operaciones y verificar un ejemplo pequeño en una copia.
3. Completar el cliente original: Agregar 2,3,5, comprobar ambos recorridos.

## Comprobación

Con Kotlin 2.2 y JDK 21, abre PowerShell en una copia de la carpeta de esta unidad y compila únicamente sus archivos:

```powershell
kotlinc -jvm-target 21 ListaDobleCircular.kt MainListaDobleCircular.kt -include-runtime -d "$env:TEMP\ct-kotlin-unit.jar"
java -jar "$env:TEMP\ct-kotlin-unit.jar"
```

Salida esperada:

```text
[2, 3, 5]
```

## Reto o precisión

Explicar qué enlaces cambian al añadir otro nodo; el inverso se verifica aunque no se imprime.

Esta guía se consulta, no se mecanografía.
