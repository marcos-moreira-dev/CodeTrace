# Administración de datos maestros

## ¿Qué clase de producto es?

Un sistema administrativo mantiene registros que otros procesos necesitan. CRUD significa crear, consultar, actualizar y eliminar; la eliminación física no siempre es apropiada cuando existen referencias históricas.

## Conceptos y flujo

Registro, identidad, formulario, búsqueda, validación, estado. Consultar → editar → validar → guardar.

## Reglas del dominio

La identidad de un registro debe permanecer estable; prevenir duplicados y distinguir baja lógica de eliminación. La interfaz no reemplaza restricciones de base de datos.

## Qué representa este arquetipo

El ejercicio enseña gestión en memoria, no persistencia comercial.

![Resultado real del arquetipo](capturas/escritorio.png)

[Capturas y variantes](capturas/README.md) · [Diseño](DISENO.md) · [Orden de construcción](BUILD_ORDER.md)

Este documento se consulta antes de BUILD_ORDER.md. No es un ejercicio de mecanografía.
