# Adapter — Java 21

## Concepto y papel en el integrador

TelemetriaLegada devuelve una latencia ficticia de 42000 microsegundos. AdaptadorPing divide entre mil usando aritmética entera; no mide una conexión real.

Este patrón aporta colaboradores a la partida principal. El Main local es una demostración independiente, no es invocado por la fachada.

## Bottom-up

1. `VistaPing.java` — Declarar mostrarPing.
2. `TelemetriaLegada.java` — Definir dato de origen.
3. `AdaptadorPing.java` — Implementar contrato y conversión.
4. `MainAdapterCS.java` — Consumir el adaptador mediante VistaPing.

## Top-down

1. `MainAdapterCS.java` — Bosquejar el resultado: Consumir el adaptador mediante VistaPing.
2. `AdaptadorPing.java` — Implementar contrato y conversión.
3. `TelemetriaLegada.java` — Definir dato de origen.
4. `VistaPing.java` — Declarar mostrarPing.
5. `MainAdapterCS.java` — Completar el cliente y verificar.

Los bocetos pueden no compilar hasta completar los contratos y clases requeridos.

## Híbrido y comprobación

Reconstruir primero el contrato y un caso pequeño; después completar la demostración. Desde PowerShell en una copia de esta subcarpeta con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out VistaPing.java TelemetriaLegada.java AdaptadorPing.java MainAdapterCS.java
java -cp out codetrace.practica.counterstrike.adapter.MainAdapterCS
```

Resultado esperado:

```text
Ping: 42 ms
```

## Reto

Distinguir unidad del proveedor y unidad del cliente.

Esta guía se consulta, no se mecanografía.
