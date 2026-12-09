# Tablero de trabajo

## ¿Qué clase de producto es?

Kanban visualiza trabajo que atraviesa etapas. Una tarjeta representa una tarea; las columnas indican estado y hacen visible dónde se acumulan pendientes.

## Conceptos y flujo

Una tarjeta representa un trabajo; su identificador conserva su identidad al cambiar de columna. En este taller las columnas corresponden a Recibido, En reparación y Entregado.

Un flujo de trabajo general puede incluir responsables, prioridades y transiciones autorizadas.

## Reglas del dominio

En sistemas reales, las transiciones pueden estar restringidas por reglas del negocio. Un tablero no mide productividad por sí solo. La interacción por arrastre no debe ser la única alternativa accesible.

## Representación del concepto

Estados y tarjetas del ejercicio. Las columnas representan estados, no una máquina de estados obligatoriamente secuencial.

![Ejemplo de estados de una tarea y transiciones entre ellos.](concepto.svg)

## Qué representa este arquetipo

`Trabajo` almacena id, equipo, detalle y estado. `mover()` actualiza el estado de la tarjeta identificada sin crear un trabajo distinto ni imponer transiciones entre estados. Por ejemplo, R01 conserva su identidad si pasa de Recibido a En reparación.

El ejercicio ilustra cambios de estado y alternativas mediante botones; no implementa responsables, prioridades ni reglas de transición de un taller real.

![Resultado real del arquetipo](capturas/escritorio.png)

[Capturas y variantes](capturas/README.md) · [Diseño](DISENO.md) · [Orden de construcción](BUILD_ORDER.md)

Este documento se consulta antes de BUILD_ORDER.md. No es un ejercicio de mecanografía.
