# Monitor de datos temporales

## ¿Qué clase de producto es?

Un monitor recoge muestras sucesivas para visualizar cómo cambia una magnitud. Cada muestra tiene tiempo y valor; una serie permite reconocer variaciones y tendencias.

## Conceptos y flujo

Muestra, instante, unidad, intervalo, serie, historial. Muestrear → almacenar → visualizar → interpretar.

## Reglas del dominio

No confundir frecuencia de muestreo con velocidad de dibujo; limitar el historial para evitar crecimiento ilimitado. Las muestras de prueba no son mediciones reales.

## Representación del concepto

Relación entre tiempo, muestras e historial. La curva es ilustrativa, no una medición.

![Relación entre tiempo, muestras e historial. La curva es ilustrativa, no una medición.](concepto.svg)

## Qué representa este arquetipo

Sample contiene un índice y un porcentaje sintético. SampleGenerator calcula `50 + 35 * sin(tick / 5.0)`, con valores entre 15 y 85. MonitorApp dibuja 30 muestras iniciales; Timeline añade nuevas muestras con un intervalo nominal de 500 ms al pulsar Start y conserva hasta 60. El eje X representa índices de muestra, no marcas de tiempo de mediciones reales. La curva conceptual del SVG no reproduce necesariamente esta función. No diagnostica equipos.

![Resultado real del arquetipo](resultado.png)

[Orden de construcción](BUILD_ORDER.md) · La captura es evidencia del arquetipo, no una imagen conceptual externa.

Este documento se consulta antes de BUILD_ORDER.md. No es un ejercicio de mecanografía.
