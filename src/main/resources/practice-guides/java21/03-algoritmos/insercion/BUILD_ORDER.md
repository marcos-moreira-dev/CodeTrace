# Ordenamiento por inserción — Java 21

## Concepto

Ordena el arreglo recibido manteniendo un prefijo ordenado. Desplaza solo valores estrictamente mayores; preserva estabilidad. No contiene main.

## Bottom-up

1. `Insercion.java` — Implementar ordenar, clave, desplazamiento y colocación.
2. Comprobar en la misma fuente o con cliente temporal: En un cliente temporal, ordenar [5,1,3,3,2].

## Top-down

1. `Insercion.java` — Partir del caso esperado: En un cliente temporal, ordenar [5,1,3,3,2].
2. Deducir contrato y completar el algoritmo: Implementar ordenar, clave, desplazamiento y colocación.

La referencia contiene una fuente; no es necesario dividirla en archivos adicionales.

## Híbrido y comprobación

Reconstruir primero un caso pequeño; completar el algoritmo y verificar casos límite. Desde PowerShell en una copia de esta carpeta con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out Insercion.java

```

No hay main: compila el módulo y crea un cliente temporal en una copia para ejecutarlo.

Resultado esperado:

```text
Sin salida propia; el arreglo del cliente temporal debe quedar [1,2,3,3,5].
```

## Reto

Contar desplazamientos para datos descendentes.

Esta guía se consulta, no se mecanografía.
