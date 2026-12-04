# Hash abierto hasta saturación

Sondeo lineal con capacidad fija; permite llenar todas las celdas y comprueba saturación. No implementa encadenamiento ni borrado.

## Bottom-up (orden recomendado)

1. `HashAbierto.java`
2. `MainHashAbierto.java`

Dentro de la implementación: Constructor → poner → actualizar clave → buscar → cantidad → cliente..

## Top-down

1. Bosqueja `MainHashAbierto.java` con las operaciones que necesitas.
2. Define e implementa `HashAbierto.java`.
3. Completa y ejecuta el cliente. El boceto inicial no necesita compilar.

## Híbrido

Constructor → poner → actualizar clave → buscar → cantidad → cliente.. Prueba primero el caso más pequeño antes de añadir otra operación. Los nodos privados o records internos son parte de su clase, no archivos obligatorios.

## Reto de comprensión

Con dos celdas, guarda A=1, B=2, actualiza A=3 y verifica que C no cabe.

Compila la unidad y ejecuta el cliente con los comandos de sus cabeceras. Trabaja en una copia de la referencia.
