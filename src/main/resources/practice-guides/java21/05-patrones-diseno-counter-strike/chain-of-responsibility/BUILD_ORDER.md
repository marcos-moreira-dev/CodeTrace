# Chain of Responsibility — Java 21

## Concepto y papel en el integrador

Los avisos se clasifican por tipo. Cada manejador responde o delega; la cadena puede terminar sin responsable. No notifica simultáneamente a todos.

Este patrón aporta colaboradores a la partida principal. El Main local es una demostración independiente, no es invocado por la fachada.

## Bottom-up

1. `TipoAviso.java` — Definir categorías.
2. `AvisoRonda.java` — Definir record y validación.
3. `ManejadorAviso.java` — Definir enlazar, atender y delegar.
4. `ManejadorRescate.java` — Atender REHEN.
5. `ManejadorReconocimiento.java` — Atender RIVAL.
6. `ManejadorInventario.java` — Atender EQUIPAMIENTO.
7. `MainCadenaCS.java` — Enlazar los tres manejadores y comprobar los cuatro avisos.

## Top-down

1. `MainCadenaCS.java` — Bosquejar el resultado: Enlazar los tres manejadores y comprobar los cuatro avisos.
2. `ManejadorInventario.java` — Atender EQUIPAMIENTO.
3. `ManejadorReconocimiento.java` — Atender RIVAL.
4. `ManejadorRescate.java` — Atender REHEN.
5. `ManejadorAviso.java` — Definir enlazar, atender y delegar.
6. `AvisoRonda.java` — Definir record y validación.
7. `TipoAviso.java` — Definir categorías.
8. `MainCadenaCS.java` — Completar el cliente y verificar.

Los bocetos pueden no compilar hasta completar los contratos y clases requeridos.

## Híbrido y comprobación

Reconstruir primero el contrato y un caso pequeño; después completar la demostración. Desde PowerShell en una copia de esta subcarpeta con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out TipoAviso.java AvisoRonda.java ManejadorAviso.java ManejadorRescate.java ManejadorReconocimiento.java ManejadorInventario.java MainCadenaCS.java
java -cp out codetrace.practica.counterstrike.cadena.MainCadenaCS
```

Resultado esperado:

```text
Rescate: rehén virtual liberado
Reconocimiento: rival marcado en el minimapa
Inventario: MP9 registrado como objeto virtual
Sin responsable: evento del servidor no reconocido
```

## Reto

Trazar un aviso OTRO por todos los eslabones.

Esta guía se consulta, no se mecanografía.
