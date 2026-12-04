# Strategy: reglas de puntos

TablaPuntos delega el cálculo a ReglaPuntos; las dos implementaciones usan multiplicadores distintos. Son reglas ficticias.

## Bottom-up
1. `ReglaPuntos.java`
2. `ReglaCasual.java`
3. `ReglaCompetitiva.java`
4. `TablaPuntos.java`
5. `MainPuntuacionCS.java`

## Top-down
Bosqueja `MainPuntuacionCS.java` para entender el resultado; define los contratos y tipos anteriores, implementa sus colaboradores y vuelve al cliente.

## Híbrido
Implementa una regla, la tabla y el cliente; agrega una segunda regla y cambia la referencia.

## Reto
Dos victorias producen 4 o 6 puntos según la regla.

Compila desde la raíz Java 21 con los comandos de las cabeceras. Trabaja en una copia.
