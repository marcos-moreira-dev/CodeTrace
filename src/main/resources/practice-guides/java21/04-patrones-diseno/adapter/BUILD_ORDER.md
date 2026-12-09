# Adapter — Java 21

## Concepto

El cliente depende del contrato SensorCelsius y el proveedor legado entrega Fahrenheit. El adaptador conserva el proveedor y traduce unidades por composición; la interfaz no ejecuta la conversión.

## Bottom-up

1. `SensorCelsius.java` — Declarar leerCelsius.
2. `TermometroLegado.java` — Definir el dato Fahrenheit y lecturaFahrenheit.
3. `AdaptadorTemperatura.java` — Implementar SensorCelsius y la conversión.
4. `MainAdapter.java` — Crear proveedor de 77 Fahrenheit, adaptarlo y pasar a mostrar.

## Top-down

1. `MainAdapter.java` — Bosquejar el uso y resultado: Crear proveedor de 77 Fahrenheit, adaptarlo y pasar a mostrar.
2. `AdaptadorTemperatura.java` — Implementar SensorCelsius y la conversión.
3. `TermometroLegado.java` — Definir el dato Fahrenheit y lecturaFahrenheit.
4. `SensorCelsius.java` — Declarar leerCelsius.
5. `MainAdapter.java` — Completar el cliente y comprobar.

Los bocetos pueden no compilar hasta completar todos los contratos y clases requeridos. Conserva los tipos internos en su archivo original.

## Híbrido

1. Reconstruir el contrato y un colaborador mínimo.
2. Completar las restantes responsabilidades y comprobar un caso pequeño.
3. Ejecutar el cliente original y contrastar su comportamiento.

## Comprobación

Desde PowerShell en una copia de esta unidad, con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out SensorCelsius.java TermometroLegado.java AdaptadorTemperatura.java MainAdapter.java
java -cp out codetrace.practica.adapter.MainAdapter
```

Si falla javac, no ejecutes el cliente.

Resultado esperado:

```text
Temperatura: 25.0 °C (el separador decimal depende de la configuración regional)
```

## Reto

Trazar la llamada desde mostrar hasta el proveedor y el retorno convertido.

Esta guía se consulta, no se mecanografía.

## Diagrama explicativo

![Flujo del ejemplo](flujo.svg)
