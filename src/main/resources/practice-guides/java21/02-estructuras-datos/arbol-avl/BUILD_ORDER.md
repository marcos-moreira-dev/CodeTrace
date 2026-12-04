# Árbol AVL

El nodo privado contiene valor, altura e hijos. La inserción actualiza alturas y aplica rotaciones para mantener el balance.

## Bottom-up (orden recomendado)

1. `ArbolAVL.java`
2. `MainArbolAVL.java`

Dentro de la implementación: Nodo y altura → inserción BST → rotaciones → balance → inorden y validar → cliente..

## Top-down

1. Bosqueja `MainArbolAVL.java` con las operaciones que necesitas.
2. Define e implementa `ArbolAVL.java`.
3. Completa y ejecuta el cliente. El boceto inicial no necesita compilar.

## Híbrido

Nodo y altura → inserción BST → rotaciones → balance → inorden y validar → cliente.. Prueba primero el caso más pequeño antes de añadir otra operación. Los nodos privados o records internos son parte de su clase, no archivos obligatorios.

## Reto de comprensión

Inserta 1, 2, 3; dibuja la rotación izquierda. El cliente inserta 1..15 y verifica altura 4.

Compila la unidad y ejecuta el cliente con los comandos de sus cabeceras. Trabaja en una copia de la referencia.

## Diagrama explicativo

![Representación de la estructura](estructura.svg)
