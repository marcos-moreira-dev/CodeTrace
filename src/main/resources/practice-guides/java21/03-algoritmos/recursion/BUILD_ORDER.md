# Fibonacci memoizado — Java 21

## Concepto

La recursión almacena subresultados en cache y reduce recálculo a O(n). La tabla y pila usan O(n). Se limita n a 92 por long firmado.

## Bottom-up

1. `FibonacciMemoizado.java` — Definir calcular con caso base y cache; fibonacci con validación y centinela; main.
2. Comprobar en la misma fuente o con cliente temporal: Calcular F(40).

## Top-down

1. `FibonacciMemoizado.java` — Partir del caso esperado: Calcular F(40).
2. Deducir contrato y completar el algoritmo: Definir calcular con caso base y cache; fibonacci con validación y centinela; main.

La referencia contiene una fuente; no es necesario dividirla en archivos adicionales.

## Híbrido y comprobación

Reconstruir primero un caso pequeño; completar el algoritmo y verificar casos límite. Desde PowerShell en una copia de esta carpeta con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out FibonacciMemoizado.java
java -cp out codetrace.practica.fibonacci.FibonacciMemoizado
```

Si falla javac, no ejecutes el cliente.

Resultado esperado:

```text
F(40) = 102334155
```

## Reto

Probar 0, 1 y el rechazo de 93.

Esta guía se consulta, no se mecanografía.
