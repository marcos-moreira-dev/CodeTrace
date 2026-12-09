# Decorator — Java 21

## Concepto y papel en el integrador

El decorador conserva AvisoEquipo y envuelve otro objeto. La base contiene el texto; los decoradores agregan prefijos al delegar.

Este patrón aporta colaboradores a la partida principal. El Main local es una demostración independiente, no es invocado por la fachada.

## Bottom-up

1. `AvisoEquipo.java` — Declarar texto.
2. `AvisoBase.java` — Definir aviso original.
3. `DecoradorAviso.java` — Definir envoltorio abstracto.
4. `AvisoUrgente.java` — Implementar prefijo de urgencia.
5. `AvisoDeRonda.java` — Implementar prefijo de ronda.
6. `MainDecoratorCS.java` — Componer AvisoDeRonda sobre AvisoUrgente y mostrar el resultado.

## Top-down

1. `MainDecoratorCS.java` — Bosquejar el resultado: Componer AvisoDeRonda sobre AvisoUrgente y mostrar el resultado.
2. `AvisoDeRonda.java` — Implementar prefijo de ronda.
3. `AvisoUrgente.java` — Implementar prefijo de urgencia.
4. `DecoradorAviso.java` — Definir envoltorio abstracto.
5. `AvisoBase.java` — Definir aviso original.
6. `AvisoEquipo.java` — Declarar texto.
7. `MainDecoratorCS.java` — Completar el cliente y verificar.

Los bocetos pueden no compilar hasta completar los contratos y clases requeridos.

## Híbrido y comprobación

Reconstruir primero el contrato y un caso pequeño; después completar la demostración. Desde PowerShell en una copia de esta subcarpeta con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out AvisoEquipo.java AvisoBase.java DecoradorAviso.java AvisoUrgente.java AvisoDeRonda.java MainDecoratorCS.java
java -cp out codetrace.practica.counterstrike.decorator.MainDecoratorCS
```

Resultado esperado:

```text
[RONDA 12] [URGENTE] Rehén virtual rescatado
```

## Reto

Invertir envoltorios y predecir el orden.

Esta guía se consulta, no se mecanografía.
