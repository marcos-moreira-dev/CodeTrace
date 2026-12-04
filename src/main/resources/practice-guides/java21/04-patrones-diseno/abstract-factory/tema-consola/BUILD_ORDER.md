# Abstract Factory — guía de construcción

**Objetivo:** Producir botones y diálogos de un mismo tema.

Las interfaces Boton y Dialogo describen los productos; Fabrica reúne ambos contratos. Las dos fábricas concretas producen variantes compatibles. El cliente pinta una pantalla sin elegir cada producto por separado.

## Bottom-up — recomendado para una primera reconstrucción

1. `Boton.java`
2. `Dialogo.java`
3. `Fabrica.java`
4. `FabricaClara.java`
5. `FabricaOscura.java`
6. `MainAbstractFactory.java`

## Top-down — bosquejar antes de implementar

1. `MainAbstractFactory.java`
2. `Fabrica.java`
3. `Boton.java`
4. `Dialogo.java`
5. `FabricaClara.java`
6. `FabricaOscura.java`

El cliente inicial es un boceto: puede no compilar hasta completar sus colaboradores. Vuelve al cliente para verificar el comportamiento.

## Híbrido

Primero define una familia de controles; implementa el tema claro, pruébalo en el cliente y agrega el tema oscuro.

## Verificación

Compila la unidad completa con el comando de sus cabeceras, en una copia. Ejecuta su cliente; conserva las salidas y las comprobaciones existentes.

**Reto:** Añade otra familia y verifica que no mezclas estilos.
