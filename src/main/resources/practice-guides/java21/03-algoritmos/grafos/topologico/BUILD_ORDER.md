# Orden topológico de Kahn — Java 21

## Concepto

Una arista A→B indica precedencia. Kahn cuenta entradas, procesa vértices de grado cero y detecta ciclos si faltan tareas. No existe necesariamente un único orden.

## Bottom-up

1. `OrdenTopologico.java` — Definir tarea, antesQue y ordenar con grados y cola.
2. `MainTopologico.java` — Construir dependencias de fases y añadir ciclo.

## Top-down

1. `MainTopologico.java` — Bosquejar el caso: Construir dependencias de fases y añadir ciclo.
2. `OrdenTopologico.java` — Definir tarea, antesQue y ordenar con grados y cola.
3. `MainTopologico.java` — Completar y verificar.

Los bocetos pueden no compilar hasta completar los módulos.

## Híbrido y comprobación

Reconstruir primero un caso pequeño; completar el algoritmo y verificar casos límite. Desde PowerShell en una copia de esta carpeta con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out OrdenTopologico.java MainTopologico.java
java -cp out codetrace.practica.grafostopologico.MainTopologico
```

Si falla javac, no ejecutes el cliente.

Resultado esperado:

```text
Orden permitido: [Fuentes, Compilar, Pruebas, Empaquetar, Desplegar]
Ciclo detectado correctamente
```

## Reto

Pruebas y Empaquetar no dependen entre sí; ambos preceden a Desplegar.

Esta guía se consulta, no se mecanografía.

## Diagrama explicativo

![Algoritmo del ejemplo](algoritmo.svg)
