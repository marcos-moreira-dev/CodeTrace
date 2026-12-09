# Command — Java 21

## Concepto

Editor es el receptor. AgregarTexto conserva la longitud previa, no una copia completa del texto; deshacer trunca a esa longitud. La secuencia LIFO del cliente hace coherente la restauración. No es un historial general de ediciones arbitrarias.

## Bottom-up

1. `Comando.java` — Declarar ejecutar y deshacer.
2. `Editor.java` — Definir StringBuilder, agregar, longitud, borrarDesde y texto.
3. `AgregarTexto.java` — Implementar estado de ejecución y restauración.
4. `MainCommand.java` — Ejecutar dos comandos y deshacer el último mediante ArrayDeque.

## Top-down

1. `MainCommand.java` — Bosquejar el uso y resultado: Ejecutar dos comandos y deshacer el último mediante ArrayDeque.
2. `AgregarTexto.java` — Implementar estado de ejecución y restauración.
3. `Editor.java` — Definir StringBuilder, agregar, longitud, borrarDesde y texto.
4. `Comando.java` — Declarar ejecutar y deshacer.
5. `MainCommand.java` — Completar el cliente y comprobar.

Los bocetos pueden no compilar hasta completar todos los contratos y clases requeridos. Conserva los tipos internos en su archivo original.

## Híbrido

1. Reconstruir el contrato y un colaborador mínimo.
2. Completar las restantes responsabilidades y comprobar un caso pequeño.
3. Ejecutar el cliente original y contrastar su comportamiento.

## Comprobación

Desde PowerShell en una copia de esta unidad, con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out Comando.java Editor.java AgregarTexto.java MainCommand.java
java -cp out codetrace.practica.patrones.command.MainCommand
```

Si falla javac, no ejecutes el cliente.

Resultado esperado:

```text
Hola
```

## Reto

Deshacer también el primero en una copia, en orden inverso.

Esta guía se consulta, no se mecanografía.

## Diagrama explicativo

![Flujo del ejemplo](flujo.svg)
