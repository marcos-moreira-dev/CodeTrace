# Búsqueda de rangos — Java 21

## Concepto

lowerBound devuelve primera posición con valor >= x; upperBound la primera con valor > x. El intervalo semiabierto contiene los iguales. No se ordena la entrada.

## Bottom-up

1. `LimitesOrdenados.java` — Implementar ambos límites con intervalo [lo,hi).
2. `MainLimitesOrdenados.java` — Buscar 3 y 4 en [1,3,3,3,5,9] y comprobar límites.

## Top-down

1. `MainLimitesOrdenados.java` — Bosquejar el caso: Buscar 3 y 4 en [1,3,3,3,5,9] y comprobar límites.
2. `LimitesOrdenados.java` — Implementar ambos límites con intervalo [lo,hi).
3. `MainLimitesOrdenados.java` — Completar y verificar.

Los bocetos pueden no compilar hasta completar los módulos.

## Híbrido y comprobación

Reconstruir primero un caso pequeño; completar el algoritmo y verificar casos límite. Desde PowerShell en una copia de esta carpeta con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out LimitesOrdenados.java MainLimitesOrdenados.java
java -cp out codetrace.practica.algoritmos.limites.MainLimitesOrdenados
```

Si falla javac, no ejecutes el cliente.

Resultado esperado:

```text
Valor 3: [1, 4)
Insertar 4 en indice: 4
```

## Reto

Probar vacío y objetivo superior al máximo.

Esta guía se consulta, no se mecanografía.

## Diagrama explicativo

![Algoritmo del ejemplo](algoritmo.svg)
