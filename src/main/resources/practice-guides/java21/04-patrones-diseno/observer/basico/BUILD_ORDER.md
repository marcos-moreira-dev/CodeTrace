# Observer con estado — Java 21

## Concepto

Observador es aquí el emisor que conserva un valor y una lista de callbacks Escucha. actualizar cambia el valor y notifica. No ofrece desuscripción.

## Bottom-up

1. `Escucha.java` — Declarar alCambiar.
2. `Observador.java` — Implementar estado, suscripción y actualización.
3. `MainObservadorBasico.java` — Registrar consola y log; actualizar a 42.

## Top-down

1. `MainObservadorBasico.java` — Bosquejar el uso y resultado: Registrar consola y log; actualizar a 42.
2. `Observador.java` — Implementar estado, suscripción y actualización.
3. `Escucha.java` — Declarar alCambiar.
4. `MainObservadorBasico.java` — Completar el cliente y comprobar.

Los bocetos pueden no compilar hasta completar todos los contratos y clases requeridos. Conserva los tipos internos en su archivo original.

## Híbrido

1. Reconstruir el contrato y un colaborador mínimo.
2. Completar las restantes responsabilidades y comprobar un caso pequeño.
3. Ejecutar el cliente original y contrastar su comportamiento.

## Comprobación

Desde PowerShell en una copia de esta unidad, con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out Escucha.java Observador.java MainObservadorBasico.java
java -cp out MainObservadorBasico
```

Si falla javac, no ejecutes el cliente.

Resultado esperado:

```text
consola=42 log=42
```

## Reto

Añadir un tercer callback en una copia.

Esta guía se consulta, no se mecanografía.
