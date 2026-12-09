# Strategy de descuentos — Java 21

## Concepto

Strategy.cobrar recibe una política Descuento y valida total no negativo. Las dos políticas se crean como lambdas en el cliente; no hay una jerarquía de implementaciones.

## Bottom-up

1. `Descuento.java` — Declarar aplicar.
2. `Strategy.java` — Definir cobrar y delegación.
3. `MainStrategy.java` — Comparar normal y fidelidad 10% sobre 100.

## Top-down

1. `MainStrategy.java` — Bosquejar el uso y resultado: Comparar normal y fidelidad 10% sobre 100.
2. `Strategy.java` — Definir cobrar y delegación.
3. `Descuento.java` — Declarar aplicar.
4. `MainStrategy.java` — Completar el cliente y comprobar.

Los bocetos pueden no compilar hasta completar todos los contratos y clases requeridos. Conserva los tipos internos en su archivo original.

## Híbrido

1. Reconstruir el contrato y un colaborador mínimo.
2. Completar las restantes responsabilidades y comprobar un caso pequeño.
3. Ejecutar el cliente original y contrastar su comportamiento.

## Comprobación

Desde PowerShell en una copia de esta unidad, con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out Descuento.java Strategy.java MainStrategy.java
java -cp out MainStrategy
```

Si falla javac, no ejecutes el cliente.

Resultado esperado:

```text
Normal: 100.0
Fidelidad: 90.0
```

## Reto

Añadir una política sin modificar Strategy.

Esta guía se consulta, no se mecanografía.
