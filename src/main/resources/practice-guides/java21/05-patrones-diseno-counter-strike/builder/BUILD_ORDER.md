# Builder — Java 21

## Concepto y papel en el integrador

El configurador mutable acumula opciones; el constructor del record valida mapa no vacío y rondas positivas. No abre un servidor.

Este patrón aporta colaboradores a la partida principal. El Main local es una demostración independiente, no es invocado por la fachada.

## Bottom-up

1. `ConfiguracionSala.java` — Definir record y constructor compacto.
2. `ConfiguradorSala.java` — Definir opciones, métodos fluidos y construir.
3. `MainBuilderCS.java` — Construir cs_office con 12 rondas y rescate habilitado.

## Top-down

1. `MainBuilderCS.java` — Bosquejar el resultado: Construir cs_office con 12 rondas y rescate habilitado.
2. `ConfiguradorSala.java` — Definir opciones, métodos fluidos y construir.
3. `ConfiguracionSala.java` — Definir record y constructor compacto.
4. `MainBuilderCS.java` — Completar el cliente y verificar.

Los bocetos pueden no compilar hasta completar los contratos y clases requeridos.

## Híbrido y comprobación

Reconstruir primero el contrato y un caso pequeño; después completar la demostración. Desde PowerShell en una copia de esta subcarpeta con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out ConfiguracionSala.java ConfiguradorSala.java MainBuilderCS.java
java -cp out codetrace.practica.counterstrike.builder.MainBuilderCS
```

Resultado esperado:

```text
Sala: cs_office, rondas=12, rehenes=true
```

## Reto

Probar cero rondas y reutilizar el configurador.

Esta guía se consulta, no se mecanografía.
