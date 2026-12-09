# Observer de eventos — Java 21

## Concepto

El centro conserva una lista de observadores y publica un Evento de forma síncrona. No hay desuscripción, deduplicación ni persistencia. Observador es un contrato funcional.

## Bottom-up

1. `Evento.java` — Definir record Evento.
2. `Observador.java` — Declarar actualizar(Evento).
3. `CentroEventos.java` — Implementar registrar y publicar.
4. `MainObserver.java` — Registrar una lambda y publicar Nueva venta.

## Top-down

1. `MainObserver.java` — Bosquejar el uso y resultado: Registrar una lambda y publicar Nueva venta.
2. `CentroEventos.java` — Implementar registrar y publicar.
3. `Observador.java` — Declarar actualizar(Evento).
4. `Evento.java` — Definir record Evento.
5. `MainObserver.java` — Completar el cliente y comprobar.

Los bocetos pueden no compilar hasta completar todos los contratos y clases requeridos. Conserva los tipos internos en su archivo original.

## Híbrido

1. Reconstruir el contrato y un colaborador mínimo.
2. Completar las restantes responsabilidades y comprobar un caso pequeño.
3. Ejecutar el cliente original y contrastar su comportamiento.

## Comprobación

Desde PowerShell en una copia de esta unidad, con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out Evento.java Observador.java CentroEventos.java MainObserver.java
java -cp out codetrace.observer.MainObserver
```

Si falla javac, no ejecutes el cliente.

Resultado esperado:

```text
Nueva venta
```

## Reto

Añadir otro suscriptor y distinguir Observer de la cadena de responsabilidad.

Esta guía se consulta, no se mecanografía.

## Diagrama explicativo

![Flujo del ejemplo](flujo.svg)
