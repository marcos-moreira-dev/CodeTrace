# Tabla hash con carga limitada

Sondeo lineal con arreglos paralelos y límite del 70 %; no borra ni crece.

## Bottom-up (orden recomendado)

1. `TablaHash.java`
2. `MainHash.java`

Dentro de la implementación: Constructor → hash inicial → poner y resolver colisión → obtener → tamaño → cliente..

## Top-down

1. Bosqueja `MainHash.java` con las operaciones que necesitas.
2. Define e implementa `TablaHash.java`.
3. Completa y ejecuta el cliente. El boceto inicial no necesita compilar.

## Híbrido

Constructor → hash inicial → poner y resolver colisión → obtener → tamaño → cliente.. Prueba primero el caso más pequeño antes de añadir otra operación. Los nodos privados o records internos son parte de su clase, no archivos obligatorios.

## Reto de comprensión

FB y Ea tienen el mismo hashCode; actualiza FB a 15 y comprueba Ea=20.

Compila la unidad y ejecuta el cliente con los comandos de sus cabeceras. Trabaja en una copia de la referencia.

## Diagrama explicativo

![Representación de la estructura](estructura.svg)
