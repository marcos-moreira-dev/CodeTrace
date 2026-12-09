# Deque — Java 21

## Concepto

Una única secuencia con enlaces dobles permite operar en ambos extremos. No es una cola concurrente ni dos colas independientes.

## Bottom-up

1. `DequeEnlazado.java` — Nodo, extremos, cuatro operaciones y cantidad.
2. `MainDeque.java` — Insertar B, A al inicio y C al final; retirar A,C,B.

## Top-down

1. `MainDeque.java` — Bosquejar el uso y resultado: Insertar B, A al inicio y C al final; retirar A,C,B.
2. `DequeEnlazado.java` — Nodo, extremos, cuatro operaciones y cantidad.
3. `MainDeque.java` — Completar el cliente y verificar.

Los bocetos pueden no compilar hasta completar dependencias. Los tipos internos permanecen en su archivo original.

## Híbrido

1. Reconstruir una operación mínima y probarla en una copia.
2. Completar las operaciones e invariantes.
3. Ejecutar el cliente original y contrastar los resultados.

## Comprobación

Desde PowerShell en una copia de esta carpeta, con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out DequeEnlazado.java MainDeque.java
java -cp out codetrace.practica.estructuras.deque.MainDeque
```

Si falla javac, no ejecutes el cliente.

Salida esperada:

```text
Operaciones en ambos extremos OK
```

## Reto

Identificar operaciones FIFO y LIFO.

Esta guía se consulta, no se mecanografía.
