# Cambio mínimo de monedas — Java 21

## Concepto

Voraz toma denominaciones mayores primero y puede fallar aunque exista solución. DP calcula mínimo para montos crecientes, con denominaciones reutilizables. -1 en DP indica imposibilidad; en voraz solo indica que su estrategia falló.

## Bottom-up

1. `Monedas.java` — Implementar validar, voraz y dinamica.
2. `MainMonedas.java` — Comparar 1,3,4 para monto 6 y comprobar contraejemplo con 3,4.

## Top-down

1. `MainMonedas.java` — Bosquejar el caso: Comparar 1,3,4 para monto 6 y comprobar contraejemplo con 3,4.
2. `Monedas.java` — Implementar validar, voraz y dinamica.
3. `MainMonedas.java` — Completar y verificar.

Los bocetos pueden no compilar hasta completar los módulos.

## Híbrido y comprobación

Reconstruir primero un caso pequeño; completar el algoritmo y verificar casos límite. Desde PowerShell en una copia de esta carpeta con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out Monedas.java MainMonedas.java
java -cp out codetrace.practica.monedas.MainMonedas
```

Si falla javac, no ejecutes el cliente.

Resultado esperado:

```text
Voraz: 3
Óptimo DP: 2
```

## Reto

Trazar dp[0..6] y distinguir los dos significados de -1.

Esta guía se consulta, no se mecanografía.

## Diagrama explicativo

![Algoritmo del ejemplo](algoritmo.svg)
