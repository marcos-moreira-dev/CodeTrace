# Lista doble

Primero y ultimo mantienen los extremos; cada nodo tiene dos referencias.

## Bottom-up (orden recomendado)

1. `ListaDoble.java`
2. `MainListaDoble.java`

Dentro de la implementación: Nodo → agregarPrimero → agregarUltimo → quitarUltimo → adelante y atras → cliente..

## Top-down

1. Bosqueja `MainListaDoble.java` con las operaciones que necesitas.
2. Define e implementa `ListaDoble.java`.
3. Completa y ejecuta el cliente. El boceto inicial no necesita compilar.

## Híbrido

Nodo → agregarPrimero → agregarUltimo → quitarUltimo → adelante y atras → cliente.. Prueba primero el caso más pequeño antes de añadir otra operación. Los nodos privados o records internos son parte de su clase, no archivos obligatorios.

## Reto de comprensión

Tras insertar A, B y Z al inicio, quita B y predice los recorridos Z,A y A,Z.

Compila la unidad y ejecuta el cliente con los comandos de sus cabeceras. Trabaja en una copia de la referencia.

## Diagrama explicativo

![Representación de la estructura](estructura.svg)
