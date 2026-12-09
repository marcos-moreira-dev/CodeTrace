# Fábrica simple — Java 21

## Concepto y papel en el integrador

FabricaMensaje devuelve MensajeSala y oculta la construcción de MensajeChat. No es Factory Method ni un chat de red.

Esta demostración es adicional: no interviene directamente en la partida principal.

## Bottom-up

1. `MensajeSala.java` — Declarar mostrar.
2. `MensajeChat.java` — Definir record y texto.
3. `FabricaMensaje.java` — Implementar crearAvisoDeRonda.
4. `MainFactoryCS.java` — Crear un aviso de inicio de ronda.

## Top-down

1. `MainFactoryCS.java` — Bosquejar el resultado: Crear un aviso de inicio de ronda.
2. `FabricaMensaje.java` — Implementar crearAvisoDeRonda.
3. `MensajeChat.java` — Definir record y texto.
4. `MensajeSala.java` — Declarar mostrar.
5. `MainFactoryCS.java` — Completar el cliente y verificar.

Los bocetos pueden no compilar hasta completar los contratos y clases requeridos.

## Híbrido y comprobación

Reconstruir primero el contrato y un caso pequeño; después completar la demostración. Desde PowerShell en una copia de esta subcarpeta con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out MensajeSala.java MensajeChat.java FabricaMensaje.java MainFactoryCS.java
java -cp out codetrace.practica.counterstrike.factory.MainFactoryCS
```

Resultado esperado:

```text
Chat de equipo: Ronda iniciada
```

## Reto

Contrastar con el creador abstracto de Factory Method.

Esta guía se consulta, no se mecanografía.
