# Lista y matriz de adyacencia

Dos representaciones del mismo concepto: listas por vértice y matriz booleana. Ambas admiten orientación.

## Bottom-up (orden recomendado)

1. `ListaAdyacencia.java`
2. `MatrizAdyacencia.java`
3. `MainRepresentaciones.java`

Dentro de la implementación: Una representación y sus pruebas → la otra con las mismas operaciones → comparar desde MainRepresentaciones..

## Top-down

1. Bosqueja `MainRepresentaciones.java` con las operaciones que necesitas.
2. Define e implementa `ListaAdyacencia.java`.
3. Define e implementa `MatrizAdyacencia.java`.
4. Completa y ejecuta el cliente. El boceto inicial no necesita compilar.

## Híbrido

Una representación y sus pruebas → la otra con las mismas operaciones → comparar desde MainRepresentaciones.. Prueba primero el caso más pequeño antes de añadir otra operación. Los nodos privados o records internos son parte de su clase, no archivos obligatorios.

## Reto de comprensión

Para 3 vértices y aristas no dirigidas 0–1 y 1–2, dibuja una matriz simétrica y las listas correspondientes.

Compila la unidad y ejecuta el cliente con los comandos de sus cabeceras. Trabaja en una copia de la referencia.

## Diagrama explicativo

![Representación de la estructura](estructura.svg)
