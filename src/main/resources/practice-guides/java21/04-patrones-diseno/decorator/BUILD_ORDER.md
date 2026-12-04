# Decorator — guía de construcción

**Objetivo:** Añadir comportamiento a un notificador sin cambiar su contrato.

Notificador es una interfaz funcional. Notificadores fabrica envoltorios que delegan al objeto interno; contar conserva un estado por envoltorio.

## Bottom-up — recomendado para una primera reconstrucción

1. `Notificador.java`
2. `Notificadores.java`
3. `MainDecorator.java`

## Top-down — bosquejar antes de implementar

1. `MainDecorator.java`
2. `Notificador.java`
3. `Notificadores.java`

El cliente inicial es un boceto: puede no compilar hasta completar sus colaboradores. Vuelve al cliente para verificar el comportamiento.

## Híbrido

Implementa el notificador de consola, después el prefijo y por último el contador.

## Verificación

Compila la unidad completa con el comando de sus cabeceras, en una copia. Ejecuta su cliente; conserva las salidas y las comprobaciones existentes.

**Reto:** Intercambia el orden de contar y prefijar y observa las salidas.
