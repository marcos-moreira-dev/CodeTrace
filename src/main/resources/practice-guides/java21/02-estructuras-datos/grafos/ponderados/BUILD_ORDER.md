# Grafo ponderado

El record Arista contiene destino y peso. Los vértices son índices y cada origen posee una lista de aristas.

## Bottom-up (orden recomendado)

1. `GrafoPonderado.java`
2. `MainGrafoPonderado.java`

Dentro de la implementación: Record y listas → constructor → validar ambos índices y peso → conectar → vecinos → cliente..

## Top-down

1. Bosqueja `MainGrafoPonderado.java` con las operaciones que necesitas.
2. Define e implementa `GrafoPonderado.java`.
3. Completa y ejecuta el cliente. El boceto inicial no necesita compilar.

## Híbrido

Record y listas → constructor → validar ambos índices y peso → conectar → vecinos → cliente.. Prueba primero el caso más pequeño antes de añadir otra operación. Los nodos privados o records internos son parte de su clase, no archivos obligatorios.

## Reto de comprensión

Compara 0→1 (4.5) con 1→0 (6); prueba un destino inválido y verifica que no cambie el grafo.

Compila la unidad y ejecuta el cliente con los comandos de sus cabeceras. Trabaja en una copia de la referencia.
