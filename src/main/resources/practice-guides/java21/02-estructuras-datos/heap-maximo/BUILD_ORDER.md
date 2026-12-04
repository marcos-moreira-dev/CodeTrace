# Heap máximo

Un arreglo representa un árbol completo. Cada padre es mayor o igual a sus hijos; no equivale a BST.

## Bottom-up (orden recomendado)

1. `HeapMaximo.java`
2. `MainHeapMaximo.java`

Dentro de la implementación: Lista → intercambiar → insertar subiendo → extraer bajando → vacio → cliente..

## Top-down

1. Bosqueja `MainHeapMaximo.java` con las operaciones que necesitas.
2. Define e implementa `HeapMaximo.java`.
3. Completa y ejecuta el cliente. El boceto inicial no necesita compilar.

## Híbrido

Lista → intercambiar → insertar subiendo → extraer bajando → vacio → cliente.. Prueba primero el caso más pequeño antes de añadir otra operación. Los nodos privados o records internos son parte de su clase, no archivos obligatorios.

## Reto de comprensión

Inserta 3, 8 y 5: predice la raíz y la extracción máxima.

Compila la unidad y ejecuta el cliente con los comandos de sus cabeceras. Trabaja en una copia de la referencia.
