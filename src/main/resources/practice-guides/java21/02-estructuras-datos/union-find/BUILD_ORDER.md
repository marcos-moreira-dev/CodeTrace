# Conjuntos disjuntos

Los arreglos padre y tamanio representan componentes; representante comprime caminos y unir elige por tamaño.

## Bottom-up (orden recomendado)

1. `UnionFind.java`
2. `MainUnionFind.java`

Dentro de la implementación: Inicializar arreglos → representante → unir → conectados y componentes → cliente..

## Top-down

1. Bosqueja `MainUnionFind.java` con las operaciones que necesitas.
2. Define e implementa `UnionFind.java`.
3. Completa y ejecuta el cliente. El boceto inicial no necesita compilar.

## Híbrido

Inicializar arreglos → representante → unir → conectados y componentes → cliente.. Prueba primero el caso más pequeño antes de añadir otra operación. Los nodos privados o records internos son parte de su clase, no archivos obligatorios.

## Reto de comprensión

Con 5 elementos une 0–1 y 1–2; la tercera unión 0–2 no cambia las tres componentes.

Compila la unidad y ejecuta el cliente con los comandos de sus cabeceras. Trabaja en una copia de la referencia.
