# Observer — Java 21

## Concepto y papel en el integrador

El emisor conserva una lista de observadores y notifica a todos síncronamente. No es el marcador autoritativo ni implementa desuscripción. PantallaEspectador se utiliza solo en el cliente local; el controlador utiliza una lambda.

Este patrón aporta colaboradores a la partida principal. El Main local es una demostración independiente, no es invocado por la fachada.

## Bottom-up

1. `ObservadorPuntuacion.java` — Declarar actualizar.
2. `MarcadorRonda.java` — Implementar suscribir y anotar.
3. `PantallaEspectador.java` — Implementar la presentación de eventos.
4. `MainObserverCS.java` — Suscribir PantallaEspectador y publicar CT=2 y T=1.

## Top-down

1. `MainObserverCS.java` — Bosquejar el resultado: Suscribir PantallaEspectador y publicar CT=2 y T=1.
2. `PantallaEspectador.java` — Implementar la presentación de eventos.
3. `MarcadorRonda.java` — Implementar suscribir y anotar.
4. `ObservadorPuntuacion.java` — Declarar actualizar.
5. `MainObserverCS.java` — Completar el cliente y verificar.

Los bocetos pueden no compilar hasta completar los contratos y clases requeridos.

## Híbrido y comprobación

Reconstruir primero el contrato y un caso pequeño; después completar la demostración. Desde PowerShell en una copia de esta subcarpeta con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out ObservadorPuntuacion.java MarcadorRonda.java PantallaEspectador.java MainObserverCS.java
java -cp out codetrace.practica.counterstrike.observer.MainObserverCS
```

Resultado esperado:

```text
HUD: CT=2
HUD: T=1
```

## Reto

Añadir otro receptor y observar la diferencia con la cadena.

Esta guía se consulta, no se mecanografía.
