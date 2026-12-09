# Command — Java 21

## Concepto y papel en el integrador

MarcadorPartida conserva los puntos CT. SumarRondaCt modifica el receptor y permite revertir una ejecución. El comando controla su propio estado; no guarda una copia del marcador.

Este patrón aporta colaboradores a la partida principal. El Main local es una demostración independiente, no es invocado por la fachada.

## Bottom-up

1. `ComandoMarcador.java` — Declarar ejecutar y deshacer.
2. `MarcadorPartida.java` — Definir sumar, restar y consultar.
3. `SumarRondaCt.java` — Implementar el comando reversible.
4. `MainCommandCS.java` — Ejecutar y deshacer sobre el mismo marcador.

## Top-down

1. `MainCommandCS.java` — Bosquejar el resultado: Ejecutar y deshacer sobre el mismo marcador.
2. `SumarRondaCt.java` — Implementar el comando reversible.
3. `MarcadorPartida.java` — Definir sumar, restar y consultar.
4. `ComandoMarcador.java` — Declarar ejecutar y deshacer.
5. `MainCommandCS.java` — Completar el cliente y verificar.

Los bocetos pueden no compilar hasta completar los contratos y clases requeridos.

## Híbrido y comprobación

Reconstruir primero el contrato y un caso pequeño; después completar la demostración. Desde PowerShell en una copia de esta subcarpeta con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out ComandoMarcador.java MarcadorPartida.java SumarRondaCt.java MainCommandCS.java
java -cp out codetrace.practica.counterstrike.command.MainCommandCS
```

Resultado esperado:

```text
Tras ejecutar: CT=1
Tras deshacer: CT=0
```

## Reto

Probar deshacer sin ejecutar.

Esta guía se consulta, no se mecanografía.
