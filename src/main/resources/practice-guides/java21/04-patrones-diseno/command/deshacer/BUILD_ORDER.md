# Command — guía de construcción

**Objetivo:** Representar una edición como objeto que puede ejecutarse y deshacerse.

Editor es el receptor. Comando declara ejecutar y deshacer. AgregarTexto guarda la longitud anterior; MainCommand conserva el historial LIFO. Solo se enseña deshacer en orden inverso.

## Bottom-up — recomendado para una primera reconstrucción

1. `Editor.java`
2. `Comando.java`
3. `AgregarTexto.java`
4. `MainCommand.java`

## Top-down — bosquejar antes de implementar

1. `MainCommand.java`
2. `Comando.java`
3. `Editor.java`
4. `AgregarTexto.java`

El cliente inicial es un boceto: puede no compilar hasta completar sus colaboradores. Vuelve al cliente para verificar el comportamiento.

## Híbrido

Haz que Editor agregue texto, crea un comando, ejecútalo; luego guarda los comandos en una pila y deshaz el último.

## Verificación

Compila la unidad completa con el comando de sus cabeceras, en una copia. Ejecuta su cliente; conserva las salidas y las comprobaciones existentes.

**Reto:** Agrega tres fragmentos y deshaz los dos últimos.

## Diagrama explicativo

![Flujo del patrón](flujo.svg)
