# Factory Method — Java 21

## Concepto

El creador abstracto fija preparar y delega crear a una subclase. El producto concreto implementa Exportador. No equivale a una fábrica simple.

## Bottom-up

1. `Exportador.java` — Declarar exportar.
2. `ExportadorTexto.java` — Implementar producto de texto.
3. `CreadorExportadores.java` — Definir crear abstracto y preparar final.
4. `CreadorTexto.java` — Implementar crear devolviendo ExportadorTexto.
5. `MainFactoryMethod.java` — Invocar preparar de CreadorTexto con Factura 001.

## Top-down

1. `MainFactoryMethod.java` — Bosquejar el uso y resultado: Invocar preparar de CreadorTexto con Factura 001.
2. `CreadorTexto.java` — Implementar crear devolviendo ExportadorTexto.
3. `CreadorExportadores.java` — Definir crear abstracto y preparar final.
4. `ExportadorTexto.java` — Implementar producto de texto.
5. `Exportador.java` — Declarar exportar.
6. `MainFactoryMethod.java` — Completar el cliente y comprobar.

Los bocetos pueden no compilar hasta completar todos los contratos y clases requeridos. Conserva los tipos internos en su archivo original.

## Híbrido

1. Reconstruir el contrato y un colaborador mínimo.
2. Completar las restantes responsabilidades y comprobar un caso pequeño.
3. Ejecutar el cliente original y contrastar su comportamiento.

## Comprobación

Desde PowerShell en una copia de esta unidad, con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out Exportador.java ExportadorTexto.java CreadorExportadores.java CreadorTexto.java MainFactoryMethod.java
java -cp out codetrace.factorymethod.MainFactoryMethod
```

Si falla javac, no ejecutes el cliente.

Resultado esperado:

```text
TEXTO: Factura 001
```

## Reto

Añadir un producto y creador sin modificar preparar.

Esta guía se consulta, no se mecanografía.
