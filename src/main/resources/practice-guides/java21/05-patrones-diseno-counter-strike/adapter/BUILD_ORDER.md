# Adapter: telemetría

VistaPing es el contrato del consumidor. TelemetriaLegada produce microsegundos y AdaptadorPing presenta milisegundos.

## Bottom-up
1. `VistaPing.java`
2. `TelemetriaLegada.java`
3. `AdaptadorPing.java`
4. `MainAdapterCS.java`

## Top-down
Bosqueja `MainAdapterCS.java` para entender el resultado; define los contratos y tipos anteriores, implementa sus colaboradores y vuelve al cliente.

## Híbrido
Esboza mostrarPing, implementa el proveedor existente, adapta la unidad y ejecuta el cliente.

## Reto
42 000 microsegundos corresponden a 42 ms.

Compila desde la raíz Java 21 con los comandos de las cabeceras. Trabaja en una copia.
