# Cuatro reinas — Java 21

## Concepto

El backtracking asigna una columna a cada fila y descarta conflictos de columna o diagonal. El arreglo parcial se reutiliza: solo importa el prefijo ya asignado. Cada solución se copia. n entre 1 y 12.

## Bottom-up

1. `CuatroReinas.java` — Definir resolver con caso base, candidatos, comprobación de conflictos y recursión; definir soluciones y main.
2. Comprobar en la misma fuente o con cliente temporal: Resolver cuatro reinas e imprimir ambas soluciones con índices base cero.

## Top-down

1. `CuatroReinas.java` — Partir del caso esperado: Resolver cuatro reinas e imprimir ambas soluciones con índices base cero.
2. Deducir contrato y completar el algoritmo: Definir resolver con caso base, candidatos, comprobación de conflictos y recursión; definir soluciones y main.

La referencia contiene una fuente; no es necesario dividirla en archivos adicionales.

## Híbrido y comprobación

Reconstruir primero un caso pequeño; completar el algoritmo y verificar casos límite. Desde PowerShell en una copia de esta carpeta con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out CuatroReinas.java
java -cp out codetrace.practica.reinas.CuatroReinas
```

Si falla javac, no ejecutes el cliente.

Resultado esperado:

```text
4 reinas: [[1, 3, 0, 2], [2, 0, 3, 1]]
```

## Reto

Dibujar ambas cuadrículas; no hace falta limpiar físicamente la celda al retroceder.

Esta guía se consulta, no se mecanografía.

## Diagrama explicativo

![Algoritmo del ejemplo](algoritmo.svg)
