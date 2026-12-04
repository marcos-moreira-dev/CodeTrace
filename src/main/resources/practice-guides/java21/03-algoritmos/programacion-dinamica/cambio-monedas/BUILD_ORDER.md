# Cambio: voraz frente a dinámica

Voraz toma denominaciones mayores primero; -1 solo significa que esa estrategia falló. DP reutiliza mínimos de montos menores.

## Bottom-up

1. `Monedas.java`
2. `MainMonedas.java`

Validación → voraz → inicializar dp[0] → transición y resultado → cliente.

## Top-down

Bosqueja el uso en `MainMonedas.java`. Después escribe `Monedas.java` y completa los clientes. El bosquejo inicial puede no compilar.

## Híbrido

Validación → voraz → inicializar dp[0] → transición y resultado → cliente. Comprueba el caso pequeño antes de incorporar la siguiente operación.

## Reto

{1,3,4}, monto 6: voraz 3 monedas y óptimo 2. {3,4}: voraz falla pero 3+3 funciona.

Compila en una copia de las referencias con los comandos de las cabeceras. Ejecuta el cliente y compara la salida esperada.

## Diagrama de ejecución

![Representación del algoritmo](algoritmo.svg)
