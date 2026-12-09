# Grafo ponderado — Java 21

## Concepto

Lista de listas de Arista indexada por vértice. Admite pesos finitos negativos y aristas repetidas. Valida ambos extremos antes de modificar; no crea inversas.

## Bottom-up

1. `GrafoPonderado.java` — Record Arista, constructor, conectar y vecinos.
2. `MainGrafoPonderado.java` — Conectar 0→1 costo 4.5, 0→2 costo 7 y 1→0 costo 6; rechazar destino 99 sin mutación parcial.

## Top-down

1. `MainGrafoPonderado.java` — Bosquejar el uso y resultado: Conectar 0→1 costo 4.5, 0→2 costo 7 y 1→0 costo 6; rechazar destino 99 sin mutación parcial.
2. `GrafoPonderado.java` — Record Arista, constructor, conectar y vecinos.
3. `MainGrafoPonderado.java` — Completar el cliente y verificar.

Los bocetos pueden no compilar hasta completar dependencias. Los tipos internos permanecen en su archivo original.

## Híbrido

1. Reconstruir una operación mínima y probarla en una copia.
2. Completar las operaciones e invariantes.
3. Ejecutar el cliente original y contrastar los resultados.

## Comprobación

Desde PowerShell en una copia de esta carpeta, con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out GrafoPonderado.java MainGrafoPonderado.java
java -cp out codetrace.practica.estructuras.grafoponderado.MainGrafoPonderado
```

Si falla javac, no ejecutes el cliente.

Salida esperada:

```text
Aristas de origen: [Arista[destino=1, peso=4.5], Arista[destino=2, peso=7.0]]
```

## Reto

Contrastar con Dijkstra, que requiere pesos no negativos.

Esta guía se consulta, no se mecanografía.
