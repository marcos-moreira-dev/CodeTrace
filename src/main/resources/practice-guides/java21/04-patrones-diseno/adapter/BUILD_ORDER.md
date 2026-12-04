# Adapter — guía de construcción

**Objetivo:** Leer en Celsius un termómetro que entrega Fahrenheit.

SensorCelsius es lo que necesita el cliente; TermometroLegado es lo que ya existe. AdaptadorTemperatura traduce entre los dos, sin modificar el proveedor.

## Bottom-up — recomendado para una primera reconstrucción

1. `SensorCelsius.java`
2. `TermometroLegado.java`
3. `AdaptadorTemperatura.java`
4. `MainAdapter.java`

## Top-down — bosquejar antes de implementar

1. `MainAdapter.java`
2. `SensorCelsius.java`
3. `TermometroLegado.java`
4. `AdaptadorTemperatura.java`

El cliente inicial es un boceto: puede no compilar hasta completar sus colaboradores. Vuelve al cliente para verificar el comportamiento.

## Híbrido

Esboza mostrar(sensor), crea el termómetro legado, implementa la conversión y conecta el cliente.

## Verificación

Compila la unidad completa con el comando de sus cabeceras, en una copia. Ejecuta su cliente; conserva las salidas y las comprobaciones existentes.

**Reto:** Prueba 32 °F y 212 °F; deben corresponder a 0 °C y 100 °C.

## Diagrama explicativo

![Flujo del patrón](flujo.svg)
