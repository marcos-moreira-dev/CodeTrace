# Heap mínimo

El arreglo contiene un árbol completo donde cada padre es menor o igual a sus hijos. No está necesariamente ordenado.

## Bottom-up (orden recomendado)

1. `MinHeapDidactico.java`
2. `MainColaPrioridad.java`

Dentro de la implementación: Lista → intercambiar → insertar → extraerMinimo → vacio → cliente..

## Top-down

1. Bosqueja `MainColaPrioridad.java` con las operaciones que necesitas.
2. Define e implementa `MinHeapDidactico.java`.
3. Completa y ejecuta el cliente. El boceto inicial no necesita compilar.

## Híbrido

Lista → intercambiar → insertar → extraerMinimo → vacio → cliente.. Prueba primero el caso más pequeño antes de añadir otra operación. Los nodos privados o records internos son parte de su clase, no archivos obligatorios.

## Reto de comprensión

Predice las extracciones 1, 2, 5, 7, 9 del cliente.

Compila la unidad y ejecuta el cliente con los comandos de sus cabeceras. Trabaja en una copia de la referencia.

## Diagrama explicativo

![Representación de la estructura](estructura.svg)
