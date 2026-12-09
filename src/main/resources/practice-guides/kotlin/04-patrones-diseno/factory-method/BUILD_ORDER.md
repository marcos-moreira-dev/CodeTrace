# Factory Method — Kotlin 2.2

## Concepto

La clase abstracta fija preparar y delega crear en la subclase. El producto implementa Exportador; se conserva el paquete codetrace.factorymethod.

## Bottom-up

1. `Exportador.kt` — Exportador.kt: contrato y ExportadorTexto.
2. `Fabrica.kt` — Fabrica.kt: Fabrica y FabricaTexto.
3. `MainFactoryMethod.kt` — Crear FabricaTexto a través de Fabrica y llamar preparar.

## Top-down

1. `MainFactoryMethod.kt` — Bosquejar el resultado: Crear FabricaTexto a través de Fabrica y llamar preparar.
2. `Fabrica.kt` — Fabrica.kt: Fabrica y FabricaTexto.
3. `Exportador.kt` — Exportador.kt: contrato y ExportadorTexto.
4. `MainFactoryMethod.kt` — Completar el cliente y verificar.

El orden de escritura no es el orden de compilación. Los bosquejos pueden quedar incompletos hasta definir los colaboradores. No es necesario separar tipos internos en más archivos.

## Híbrido

1. Reconstruir el contrato mínimo de la unidad.
2. Completar las operaciones y verificar un ejemplo pequeño en una copia.
3. Completar el cliente original: Crear FabricaTexto a través de Fabrica y llamar preparar.

## Comprobación

Con Kotlin 2.2 y JDK 21, abre PowerShell en una copia de la carpeta de esta unidad y compila únicamente sus archivos:

```powershell
kotlinc -jvm-target 21 Exportador.kt Fabrica.kt MainFactoryMethod.kt -include-runtime -d "$env:TEMP\ct-kotlin-unit.jar"
java -jar "$env:TEMP\ct-kotlin-unit.jar"
```

Salida esperada:

```text
TEXTO: Factura 001
```

## Reto o precisión

Añadir un producto y creador sin modificar preparar.

Esta guía se consulta, no se mecanografía.
