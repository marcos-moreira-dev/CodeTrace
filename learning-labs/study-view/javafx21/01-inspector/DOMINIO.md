# Inspector de archivos

## ¿Qué clase de producto es?

Un inspector presenta propiedades de una entidad seleccionada sin que el usuario tenga que conocer su representación interna. En archivos, nombre, tamaño y tipo describen un objeto del sistema de almacenamiento.

## Conceptos y flujo

Archivo, metadato, ruta, tamaño, selección. Seleccionar → consultar propiedades → interpretar.

## Reglas del dominio

No confundir contenido con metadatos; contemplar archivos ausentes y permisos. La selección no debe modificar el archivo.

## Qué representa este arquetipo

FileInfo representa los metadatos. FileRepository lista las entradas inmediatas de una carpeta; InspectorApp muestra una raíz con sus hijos, sin exploración recursiva. La lectura se ejecuta mediante Task en un hilo virtual y la interfaz se actualiza en onSucceeded. Un contador de revisión evita presentar resultados obsoletos. El máximo es 500 entradas; la selección no modifica archivos.

![Resultado real del arquetipo](resultado.png)

[Orden de construcción](BUILD_ORDER.md) · La captura es evidencia del arquetipo, no una imagen conceptual externa.

Este documento se consulta antes de BUILD_ORDER.md. No es un ejercicio de mecanografía.
