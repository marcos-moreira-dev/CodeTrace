# Strategy de economía — Java 21

## Concepto y papel en el integrador

El gestor delega una descripción de plan a la política elegida. No posee dinero ni modifica el saldo del jugador; valida saldo no negativo.

Este patrón aporta colaboradores a la partida principal. El Main local es una demostración independiente, no es invocado por la fachada.

## Bottom-up

1. `PoliticaCompra.java` — Declarar decidir.
2. `PoliticaEco.java` — Describir ahorro.
3. `PoliticaEquipo.java` — Describir asignación.
4. `GestorEconomia.java` — Implementar cambio de política y plan.
5. `MainStrategyCS.java` — Comparar políticas sobre 1500 créditos.

## Top-down

1. `MainStrategyCS.java` — Bosquejar el resultado: Comparar políticas sobre 1500 créditos.
2. `GestorEconomia.java` — Implementar cambio de política y plan.
3. `PoliticaEquipo.java` — Describir asignación.
4. `PoliticaEco.java` — Describir ahorro.
5. `PoliticaCompra.java` — Declarar decidir.
6. `MainStrategyCS.java` — Completar el cliente y verificar.

Los bocetos pueden no compilar hasta completar los contratos y clases requeridos.

## Híbrido y comprobación

Reconstruir primero el contrato y un caso pequeño; después completar la demostración. Desde PowerShell en una copia de esta subcarpeta con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out PoliticaCompra.java PoliticaEco.java PoliticaEquipo.java GestorEconomia.java MainStrategyCS.java
java -cp out codetrace.practica.counterstrike.strategy.MainStrategyCS
```

Resultado esperado:

```text
Eco: guardar 1500 créditos
Equipo: asignar 1500 créditos virtuales
```

## Reto

Cambiar política y conservar la misma entrada.

Esta guía se consulta, no se mecanografía.
