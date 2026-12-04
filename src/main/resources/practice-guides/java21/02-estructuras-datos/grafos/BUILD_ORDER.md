# Grafo dirigido no ponderado

El mapa almacena vecinos salientes. Conectar no implica crear la arista inversa.

## Bottom-up (orden recomendado)

1. `GrafoNoPonderado.java`
2. `MainGrafo.java`

Dentro de la implementación: Mapa → agregarVertice → conectar → vecinos y contiene → cliente..

## Top-down

1. Bosqueja `MainGrafo.java` con las operaciones que necesitas.
2. Define e implementa `GrafoNoPonderado.java`.
3. Completa y ejecuta el cliente. El boceto inicial no necesita compilar.

## Híbrido

Mapa → agregarVertice → conectar → vecinos y contiene → cliente.. Prueba primero el caso más pequeño antes de añadir otra operación. Los nodos privados o records internos son parte de su clase, no archivos obligatorios.

## Reto de comprensión

Representa A→B, A→C y B→D; predice vecinos de A y B.

Compila la unidad y ejecuta el cliente con los comandos de sus cabeceras. Trabaja en una copia de la referencia.
