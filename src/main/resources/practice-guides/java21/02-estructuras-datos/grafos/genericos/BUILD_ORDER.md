# Grafo genérico

Vertice identifica por id, no por dato; GrafoGenerico almacena mapas de destinos y pesos. El record Servidor del cliente es contextual.

## Bottom-up (orden recomendado)

1. `Vertice.java`
2. `GrafoGenerico.java`
3. `MainGrafoGenerico.java`

Dentro de la implementación: Vertice e igualdad → mapa de adyacencia → conectar → consultas → cliente..

## Top-down

1. Bosqueja `MainGrafoGenerico.java` con las operaciones que necesitas.
2. Define e implementa `Vertice.java`.
3. Define e implementa `GrafoGenerico.java`.
4. Completa y ejecuta el cliente. El boceto inicial no necesita compilar.

## Híbrido

Vertice e igualdad → mapa de adyacencia → conectar → consultas → cliente.. Prueba primero el caso más pequeño antes de añadir otra operación. Los nodos privados o records internos son parte de su clase, no archivos obligatorios.

## Reto de comprensión

Construye GYE→UIO (12), GYE→CUE (18), UIO→CUE (8). Un segundo objeto con id GYE identifica al mismo vértice.

Compila la unidad y ejecuta el cliente con los comandos de sus cabeceras. Trabaja en una copia de la referencia.
