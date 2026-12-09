# Strategy de tarifas — Java 21

## Concepto

EstrategiaTarifa es una interfaz funcional. Tarifas crea lambdas; descuento captura una fracción entre cero y uno, aunque no rechaza NaN. El cliente delega el cálculo; double no es una implementación fiscal.

## Bottom-up

1. `EstrategiaTarifa.java` — Declarar total.
2. `Tarifas.java` — Crear estrategias normal y descuento.
3. `MainTarifas.java` — Comparar tarifa normal y descuento 15% sobre 100.

## Top-down

1. `MainTarifas.java` — Bosquejar el uso y resultado: Comparar tarifa normal y descuento 15% sobre 100.
2. `Tarifas.java` — Crear estrategias normal y descuento.
3. `EstrategiaTarifa.java` — Declarar total.
4. `MainTarifas.java` — Completar el cliente y comprobar.

Los bocetos pueden no compilar hasta completar todos los contratos y clases requeridos. Conserva los tipos internos en su archivo original.

## Híbrido

1. Reconstruir el contrato y un colaborador mínimo.
2. Completar las restantes responsabilidades y comprobar un caso pequeño.
3. Ejecutar el cliente original y contrastar su comportamiento.

## Comprobación

Desde PowerShell en una copia de esta unidad, con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out EstrategiaTarifa.java Tarifas.java MainTarifas.java
java -cp out codetrace.practica.tarifas.MainTarifas
```

Si falla javac, no ejecutes el cliente.

Resultado esperado:

```text
100.0
85.0
```

## Reto

Probar fracción negativa y añadir otra estrategia.

Esta guía se consulta, no se mecanografía.
