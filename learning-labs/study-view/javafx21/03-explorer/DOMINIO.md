# Explorador de archivos

## ¿Qué clase de producto es?

Un sistema de archivos organiza recursos jerárquicamente en directorios y archivos. Un explorador permite recorrer esa jerarquía y seleccionar elementos sin memorizar rutas.

## Conceptos y flujo

Directorio, archivo, ruta, nodo, padre e hijo. Navegar → listar entradas → seleccionar.

## Reglas del dominio

Evitar confundir expandir con modificar; manejar directorios vacíos, inaccesibles o enlaces; una lista puede cambiar mientras se consulta.

## Representación del concepto

Relaciones padre-hijo y rutas de un sistema de archivos. Datos ilustrativos.

![Relaciones padre-hijo y rutas de un sistema de archivos. Datos ilustrativos.](concepto.svg)

## Qué representa este arquetipo

La jerarquía del sistema de archivos es conceptual. ExplorerApp muestra una ListView de las entradas inmediatas de la carpeta, no un árbol expandible ni un panel de metadatos. El doble clic en una carpeta navega hacia ella; Up navega al padre y Browse permite seleccionar otra carpeta. El listado se limita a 100 entradas; no realiza exploración recursiva ni modificación de archivos.

![Resultado real del arquetipo](resultado.png)

[Orden de construcción](BUILD_ORDER.md) · La captura es evidencia del arquetipo, no una imagen conceptual externa.

Este documento se consulta antes de BUILD_ORDER.md. No es un ejercicio de mecanografía.
