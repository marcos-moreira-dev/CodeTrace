# Configuración de productos compatibles

## ¿Qué clase de producto es?

Un configurador permite combinar componentes para formar un producto. En un PC, procesador, placa, memoria y otros elementos deben satisfacer restricciones de compatibilidad además del presupuesto.

## Conceptos y flujo

Una opción representa un componente con identificador, nombre, precio y, cuando procede, plataforma. La compatibilidad es una restricción entre opciones; el total es el resultado de sumar sus precios.

Elegir → comprobar → resolver incompatibilidad → revisar.

## Reglas del dominio

No basta que cada pieza sea válida por separado: la combinación debe serlo. Una opción incompatible debe explicarse. El modelo simplifica el hardware real.

## Representación del concepto

Compatibilidad de plataforma entre procesador y placa según el modelo del ejercicio. Las memorias ofrecidas son DDR5, pero su compatibilidad no se valida mediante una regla adicional.

![Restricciones de socket y tipo de memoria, con una alternativa incompatible. No es una recomendación de hardware.](concepto.svg)

## Qué representa este arquetipo

`compatibles()` compara exclusivamente la plataforma del procesador con la de la placa (AM5 o LGA1700). `precioTotal()` suma las opciones seleccionadas. El ejemplo CPU AM5 (220), placa AM5 (140) y memoria 16 GB DDR5 (55) totaliza 415.

La memoria no tiene una plataforma en este modelo. No se validan tipos de memoria, firmware, consumo ni dimensiones. El ejercicio enseña restricciones y estado derivado; no es una certificación de compatibilidad física ni una recomendación de hardware.

![Resultado real del arquetipo](capturas/escritorio.png)

[Capturas y variantes](capturas/README.md) · [Diseño](DISENO.md) · [Orden de construcción](BUILD_ORDER.md)

Este documento se consulta antes de BUILD_ORDER.md. No es un ejercicio de mecanografía.
