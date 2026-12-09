# Selección de actividades — Java 21

## Concepto

Maximiza cantidad de intervalos no solapados, no ingresos. Ordena por fin y acepta inicio >= último fin; intervalos semiabiertos. Copia la entrada antes de ordenar.

## Bottom-up

1. `SeleccionActividades.java` — Definir Intervalo y validación; ordenar por fin y elegir compatibles; main.
2. Comprobar en la misma fuente o con cliente temporal: Seleccionar actividades de la agenda original.

## Top-down

1. `SeleccionActividades.java` — Partir del caso esperado: Seleccionar actividades de la agenda original.
2. Deducir contrato y completar el algoritmo: Definir Intervalo y validación; ordenar por fin y elegir compatibles; main.

La referencia contiene una fuente; no es necesario dividirla en archivos adicionales.

## Híbrido y comprobación

Reconstruir primero un caso pequeño; completar el algoritmo y verificar casos límite. Desde PowerShell en una copia de esta carpeta con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out SeleccionActividades.java
java -cp out codetrace.practica.actividades.SeleccionActividades
```

Si falla javac, no ejecutes el cliente.

Resultado esperado:

```text
[Intervalo[inicio=1, fin=4], Intervalo[inicio=5, fin=7], Intervalo[inicio=8, fin=9]]
```

## Reto

Explicar por qué elegir menor fin deja espacio para las actividades siguientes.

Esta guía se consulta, no se mecanografía.
