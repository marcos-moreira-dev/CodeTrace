# Command: modificación reversible de marcador

MarcadorPartida es el receptor; ComandoMarcador define ejecutar y deshacer. SumarRondaCt controla si ya se ejecutó.

## Bottom-up
1. `MarcadorPartida.java`
2. `ComandoMarcador.java`
3. `SumarRondaCt.java`
4. `MainCommandCS.java`

## Top-down
Bosqueja `MainCommandCS.java` para entender el resultado; define los contratos y tipos anteriores, implementa sus colaboradores y vuelve al cliente.

## Híbrido
Implementa el marcador; crea comando; ejecuta y deshaz desde el cliente.

## Reto
Verifica que deshacer una suma devuelve el marcador a su valor previo.

Compila desde la raíz Java 21 con los comandos de las cabeceras. Trabaja en una copia.
