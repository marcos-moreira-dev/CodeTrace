# Componentes fuertemente conexas

Kosaraju ejecuta DFS para finalizar, invierte aristas y ejecuta otra DFS en orden decreciente de finalización. La recursión se conserva como recurso didáctico.

## Bottom-up

1. `ComponentesFuertes.java`
2. `MainComponentesFuertes.java`

Normaliza el grafo, escribe finalizar y recolectar, invierte aristas y combina las dos DFS; ejecuta el cliente.

## Top-down

Bosqueja el uso en `MainComponentesFuertes.java`. Después escribe `ComponentesFuertes.java` y completa los clientes. El bosquejo inicial puede no compilar.

## Híbrido

Normaliza el grafo, escribe finalizar y recolectar, invierte aristas y combina las dos DFS; ejecuta el cliente. Comprueba el caso pequeño antes de incorporar la siguiente operación.

## Reto

Identifica {A,B,C}, {D,E} y {F}; una arista C→D no une las dos componentes fuertes.

Compila en una copia de las referencias con los comandos de las cabeceras. Ejecuta el cliente y compara la salida esperada.
