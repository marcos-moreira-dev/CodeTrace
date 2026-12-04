# Árbol de prefijos

Cada nodo contiene un mapa de caracteres a nodos y una marca de fin de palabra.

## Bottom-up (orden recomendado)

1. `Trie.java`
2. `MainTrie.java`

Dentro de la implementación: Nodo y raíz → insertar → nodo auxiliar → contiene y comienzaCon → cliente..

## Top-down

1. Bosqueja `MainTrie.java` con las operaciones que necesitas.
2. Define e implementa `Trie.java`.
3. Completa y ejecuta el cliente. El boceto inicial no necesita compilar.

## Híbrido

Nodo y raíz → insertar → nodo auxiliar → contiene y comienzaCon → cliente.. Prueba primero el caso más pequeño antes de añadir otra operación. Los nodos privados o records internos son parte de su clase, no archivos obligatorios.

## Reto de comprensión

Inserta casa y casco. cas es prefijo, no palabra registrada.

Compila la unidad y ejecuta el cliente con los comandos de sus cabeceras. Trabaja en una copia de la referencia.

## Diagrama explicativo

![Representación de la estructura](estructura.svg)
