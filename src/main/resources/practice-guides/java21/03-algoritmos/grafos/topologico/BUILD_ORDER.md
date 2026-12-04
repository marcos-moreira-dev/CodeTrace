# Orden topológico de dependencias

Cada arista previa→siguiente impone un requisito. Kahn cuenta entradas, libera tareas con grado cero y detecta ciclos por cantidad procesada.

## Bottom-up

1. `OrdenTopologico.java`
2. `MainTopologico.java`

Representa tareas → calcular grados → cola → liberar sucesores → detectar ciclos → cliente.

## Top-down

Bosqueja el uso en `MainTopologico.java`. Después escribe `OrdenTopologico.java` y completa los clientes. El bosquejo inicial puede no compilar.

## Híbrido

Representa tareas → calcular grados → cola → liberar sucesores → detectar ciclos → cliente. Comprueba el caso pequeño antes de incorporar la siguiente operación.

## Reto

Fuentes antes de Compilar; Pruebas y Empaquetar antes de Desplegar. Añade Desplegar→Compilar.

Compila en una copia de las referencias con los comandos de las cabeceras. Ejecuta el cliente y compara la salida esperada.

## Diagrama de ejecución

![Representación del algoritmo](algoritmo.svg)
