# Builder: configuración de sala

El record contiene el resultado y valida sus datos. ConfiguradorSala acumula opciones y devuelve el record mediante construir.

## Bottom-up
1. `ConfiguracionSala.java`
2. `ConfiguradorSala.java`
3. `MainBuilderCS.java`

## Top-down
Bosqueja `MainBuilderCS.java` para entender el resultado; define los contratos y tipos anteriores, implementa sus colaboradores y vuelve al cliente.

## Híbrido
Primero construye el record; después el builder con valores iniciales, métodos encadenados y construir.

## Reto
Cambia el número de rondas y comprueba las validaciones del record.

Compila desde la raíz Java 21 con los comandos de las cabeceras. Trabaja en una copia.
