# Strategy de puntuación — Java 21

## Concepto y papel en el integrador

TablaPuntos delega el cálculo a una regla intercambiable. Valida victorias no negativas. Los multiplicadores son ficticios y no determinan el marcador de la partida.

Esta demostración es adicional: no interviene directamente en la partida principal.

## Bottom-up

1. `ReglaPuntos.java` — Declarar calcular.
2. `ReglaCasual.java` — Multiplicar victorias por dos.
3. `ReglaCompetitiva.java` — Multiplicar victorias por tres.
4. `TablaPuntos.java` — Implementar cambio de regla y cálculo.
5. `MainPuntuacionCS.java` — Calcular dos victorias con ambas políticas.

## Top-down

1. `MainPuntuacionCS.java` — Bosquejar el resultado: Calcular dos victorias con ambas políticas.
2. `TablaPuntos.java` — Implementar cambio de regla y cálculo.
3. `ReglaCompetitiva.java` — Multiplicar victorias por tres.
4. `ReglaCasual.java` — Multiplicar victorias por dos.
5. `ReglaPuntos.java` — Declarar calcular.
6. `MainPuntuacionCS.java` — Completar el cliente y verificar.

Los bocetos pueden no compilar hasta completar los contratos y clases requeridos.

## Híbrido y comprobación

Reconstruir primero el contrato y un caso pequeño; después completar la demostración. Desde PowerShell en una copia de esta subcarpeta con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out ReglaPuntos.java ReglaCasual.java ReglaCompetitiva.java TablaPuntos.java MainPuntuacionCS.java
java -cp out codetrace.practica.counterstrike.puntuacion.MainPuntuacionCS
```

Resultado esperado:

```text
Casual: 4 puntos
Competitivo: 6 puntos
```

## Reto

Añadir otra regla sin cambiar TablaPuntos.

Esta guía se consulta, no se mecanografía.
