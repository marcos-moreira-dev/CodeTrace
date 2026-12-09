# Algoritmo de Euclides — Java 21

## Concepto

mcd acepta enteros no negativos. Repite la identidad mcd(a,b)=mcd(b,a mod b) hasta b=0. Devuelve cero para (0,0).

## Bottom-up

1. `Euclides.java` — Definir mcd, validación, resto y reasignación.
2. Comprobar en la misma fuente o con cliente temporal: Crear un cliente temporal para mcd(48,18) y mcd(9,0).

## Top-down

1. `Euclides.java` — Partir del caso esperado: Crear un cliente temporal para mcd(48,18) y mcd(9,0).
2. Deducir contrato y completar el algoritmo: Definir mcd, validación, resto y reasignación.

La referencia contiene una fuente; no es necesario dividirla en archivos adicionales.

## Híbrido y comprobación

Reconstruir primero un caso pequeño; completar el algoritmo y verificar casos límite. Desde PowerShell en una copia de esta carpeta con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out Euclides.java

```

No hay main: compila el módulo y crea un cliente temporal en una copia para ejecutarlo.

Resultado esperado:

```text
Sin salida propia; el cliente temporal debe obtener 6 y 9.
```

## Reto

Trazar los restos 12,6,0.

Esta guía se consulta, no se mecanografía.
