# Árbol binario de búsqueda

Cada nodo conserva un dato, izquierda y derecha. Los duplicados se ignoran; no se balancea.

## Bottom-up (orden recomendado)

1. `ArbolBusqueda.java`
2. `MainArbol.java`

Dentro de la implementación: Nodo → insertar → contiene → recorrido inorden → cliente..

## Top-down

1. Bosqueja `MainArbol.java` con las operaciones que necesitas.
2. Define e implementa `ArbolBusqueda.java`.
3. Completa y ejecuta el cliente. El boceto inicial no necesita compilar.

## Híbrido

Nodo → insertar → contiene → recorrido inorden → cliente.. Prueba primero el caso más pequeño antes de añadir otra operación. Los nodos privados o records internos son parte de su clase, no archivos obligatorios.

## Reto de comprensión

Con los datos 8, 3, 10, 1, 6, 14, 4, 7 predice el recorrido y si existe 2.

Compila la unidad y ejecuta el cliente con los comandos de sus cabeceras. Trabaja en una copia de la referencia.
