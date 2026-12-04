# Fábrica simple: mensajes

MensajeSala es el contrato; MensajeChat lo implementa; FabricaMensaje concentra la creación. No es Factory Method basado en herencia.

## Bottom-up
1. `MensajeSala.java`
2. `MensajeChat.java`
3. `FabricaMensaje.java`
4. `MainFactoryCS.java`

## Top-down
Bosqueja `MainFactoryCS.java` para entender el resultado; define los contratos y tipos anteriores, implementa sus colaboradores y vuelve al cliente.

## Híbrido
Escribe un mensaje concreto, define el contrato y mueve su creación a la fábrica.

## Reto
Cambia el texto de ejemplo sin modificar el contrato.

Compila desde la raíz Java 21 con los comandos de las cabeceras. Trabaja en una copia.
