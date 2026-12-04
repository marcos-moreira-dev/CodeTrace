# Tipos de grafos

Orientacion expresa dirección; Grafo combina mapas, pesos y consultas estructurales. BFS y DFS internos tienen propósitos concretos.

## Bottom-up (orden recomendado)

1. `Orientacion.java`
2. `Grafo.java`
3. `MainTiposGrafo.java`

Dentro de la implementación: Orientacion → vértices y aristas → contadores → conectividad → bipartición → ciclos/DAG → cliente por etapas..

## Top-down

1. Bosqueja `MainTiposGrafo.java` con las operaciones que necesitas.
2. Define e implementa `Orientacion.java`.
3. Define e implementa `Grafo.java`.
4. Completa y ejecuta el cliente. El boceto inicial no necesita compilar.

## Híbrido

Orientacion → vértices y aristas → contadores → conectividad → bipartición → ciclos/DAG → cliente por etapas.. Prueba primero el caso más pequeño antes de añadir otra operación. Los nodos privados o records internos son parte de su clase, no archivos obligatorios.

## Reto de comprensión

Diferencia un camino sin orientación de un DAG. Recorre el conjunto de vistos y los tres estados de DFS por separado.

Compila la unidad y ejecuta el cliente con los comandos de sus cabeceras. Trabaja en una copia de la referencia.
