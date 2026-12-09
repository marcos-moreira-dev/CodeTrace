# Gestor de registros

## ¿Qué clase de producto es?

Una aplicación de registros permite consultar y mantener entidades con atributos definidos. Una tabla facilita comparar filas; un formulario permite modificar un registro seleccionado.

## Conceptos y flujo

Registro, identificador, atributo, columna, edición, validación. Seleccionar → editar → validar → actualizar.

## Reglas del dominio

Conservar la identidad del registro; distinguir orden visual de identidad; validar campos antes de guardar. No asumir persistencia permanente.

## Qué representa este arquetipo

Product contiene nombre y stock; no tiene identificador persistente. RecordsApp utiliza la selección de TableView y reemplaza el objeto de la posición seleccionada al actualizar. Agrega y elimina productos de la lista en memoria; el formulario rechaza valores inválidos. No hay base de datos ni gestión de identidad estable fuera de esta lista.

![Resultado real del arquetipo](resultado.png)

[Orden de construcción](BUILD_ORDER.md) · La captura es evidencia del arquetipo, no una imagen conceptual externa.

Este documento se consulta antes de BUILD_ORDER.md. No es un ejercicio de mecanografía.
