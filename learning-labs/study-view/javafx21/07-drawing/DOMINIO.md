# Editor gráfico y lienzo digital

## ¿Qué clase de producto es?

Un lienzo digital es una superficie de píxeles sobre la que se dibuja usando un sistema de coordenadas. Un comando de dibujo modifica esa superficie. Un editor vectorial, en cambio, conserva figuras como objetos con propiedades; un Canvas no hace eso automáticamente.

## Conceptos y flujo

Coordenadas locales, píxel, forma, color, trazo, evento del puntero. Presionar → iniciar camino → arrastrar → dibujar.

## Reglas del dominio

El color elegido afecta al trazo siguiente; limpiar el lienzo elimina sus píxeles, no crea un historial de deshacer. El estado mostrado debe corresponder a la acción realizada.

## Representación del concepto

Sistema de coordenadas y representación rasterizada. Esquema conceptual, no captura.

![Sistema de coordenadas y representación rasterizada. Esquema conceptual, no captura.](concepto.svg)

## Qué representa este arquetipo

DrawingApp utiliza un Canvas de 650 × 360 y su GraphicsContext. Los eventos locales del puntero inician un camino y añaden segmentos; el color se toma al comenzar el gesto. Clear reemplaza el contenido por un fondo blanco. No conserva figuras editables como objetos ni historial de deshacer. El círculo y rectángulo iniciales ilustran comandos rasterizados.

![Resultado real del arquetipo](resultado.png)

[Orden de construcción](BUILD_ORDER.md) · La captura es evidencia del arquetipo, no una imagen conceptual externa.

Este documento se consulta antes de BUILD_ORDER.md. No es un ejercicio de mecanografía.
