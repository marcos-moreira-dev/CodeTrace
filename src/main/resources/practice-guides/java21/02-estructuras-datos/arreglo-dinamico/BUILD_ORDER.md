# Arreglo dinámico — Java 21

## Concepto

Tamaño lógico y capacidad son distintos. Duplicar capacidad da inserción O(1) amortizada; copiar cuesta O(n). obtener valida el índice lógico.

## Bottom-up

1. `VectorEnteros.java` — Almacenamiento de tamaño 2, cantidad, agregar, obtener, tamaño y capacidad.
2. `MainVector.java` — Agregar seis múltiplos de diez y leer el tercero.

## Top-down

1. `MainVector.java` — Bosquejar el uso y resultado: Agregar seis múltiplos de diez y leer el tercero.
2. `VectorEnteros.java` — Almacenamiento de tamaño 2, cantidad, agregar, obtener, tamaño y capacidad.
3. `MainVector.java` — Completar el cliente y verificar.

Los bocetos pueden no compilar hasta completar dependencias. Los tipos internos permanecen en su archivo original.

## Híbrido

1. Reconstruir una operación mínima y probarla en una copia.
2. Completar las operaciones e invariantes.
3. Ejecutar el cliente original y contrastar los resultados.

## Comprobación

Desde PowerShell en una copia de esta carpeta, con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out VectorEnteros.java MainVector.java
java -cp out codetrace.practica.vector.MainVector
```

Si falla javac, no ejecutes el cliente.

Salida esperada:

```text
Elementos: 6
Capacidad: 8
Tercero: 30
```

## Reto

Trazar capacidades 2→4→8.

Esta guía se consulta, no se mecanografía.
