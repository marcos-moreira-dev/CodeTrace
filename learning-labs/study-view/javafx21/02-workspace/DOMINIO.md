# Espacio de trabajo de un editor

## ¿Qué clase de producto es?

Un workspace organiza documentos y herramientas alrededor de una tarea. Un editor con pestañas distingue el conjunto de documentos abiertos del documento activo y del archivo persistido.

## Conceptos y flujo

Documento, pestaña, selección, acción. Abrir → seleccionar → consultar → cerrar. La edición y el estado modificado son conceptos de editores completos, no de esta práctica.

## Reglas del dominio

Cerrar una vista no equivale a borrar un documento. En una herramienta real los cambios sin guardar requieren una decisión.

## Qué representa este arquetipo

El ejemplo usa documentos de muestra y TextArea de solo lectura. WorkspaceApp evita pestañas duplicadas comparando el título y actualiza la barra de estado al seleccionar otra pestaña. Cerrar una pestaña no elimina el documento. No hay edición, persistencia de sesión ni detección de cambios sin guardar.

![Resultado real del arquetipo](resultado.png)

[Orden de construcción](BUILD_ORDER.md) · La captura es evidencia del arquetipo, no una imagen conceptual externa.

Este documento se consulta antes de BUILD_ORDER.md. No es un ejercicio de mecanografía.
