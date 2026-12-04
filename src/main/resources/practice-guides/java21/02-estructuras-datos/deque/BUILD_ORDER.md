# Cola de dos extremos

Cada nodo tiene previo y siguiente. Las cuatro operaciones mantienen primero, ultimo y cantidad.

## Bottom-up (orden recomendado)

1. `DequeEnlazado.java`
2. `MainDeque.java`

Dentro de la implementación: Nodo → insertarPrimero → insertarUltimo → quitarPrimero → quitarUltimo → cliente..

## Top-down

1. Bosqueja `MainDeque.java` con las operaciones que necesitas.
2. Define e implementa `DequeEnlazado.java`.
3. Completa y ejecuta el cliente. El boceto inicial no necesita compilar.

## Híbrido

Nodo → insertarPrimero → insertarUltimo → quitarPrimero → quitarUltimo → cliente.. Prueba primero el caso más pequeño antes de añadir otra operación. Los nodos privados o records internos son parte de su clase, no archivos obligatorios.

## Reto de comprensión

Inserta B, A al inicio y C al final. Extrae A, C, B.

Compila la unidad y ejecuta el cliente con los comandos de sus cabeceras. Trabaja en una copia de la referencia.
