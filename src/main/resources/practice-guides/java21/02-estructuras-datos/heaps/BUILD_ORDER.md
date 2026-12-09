# Heap mínimo — Java 21

## Concepto

Cada padre es menor o igual a sus hijos. Se implementa manualmente sobre ArrayList; no usa PriorityQueue. Los hijos deben estar dentro del tamaño.

## Bottom-up

1. `MinHeapDidactico.java` — Datos, insertar, extraerMinimo, vacio e intercambiar.
2. `MainColaPrioridad.java` — Insertar 7,2,5,1,9 y extraer hasta vaciar.

## Top-down

1. `MainColaPrioridad.java` — Bosquejar el uso y resultado: Insertar 7,2,5,1,9 y extraer hasta vaciar.
2. `MinHeapDidactico.java` — Datos, insertar, extraerMinimo, vacio e intercambiar.
3. `MainColaPrioridad.java` — Completar el cliente y verificar.

Los bocetos pueden no compilar hasta completar dependencias. Los tipos internos permanecen en su archivo original.

## Híbrido

1. Reconstruir una operación mínima y probarla en una copia.
2. Completar las operaciones e invariantes.
3. Ejecutar el cliente original y contrastar los resultados.

## Comprobación

Desde PowerShell en una copia de esta carpeta, con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out MinHeapDidactico.java MainColaPrioridad.java
java -cp out codetrace.practica.heaps.MainColaPrioridad
```

Si falla javac, no ejecutes el cliente.

Salida esperada:

```text
1
2
5
7
9
```

## Reto

Comparar con heap máximo y FIFO; la raíz no tiene padre.

Esta guía se consulta, no se mecanografía.

## Diagrama explicativo

![Estructura del ejemplo](estructura.svg)
