# Hash abierto hasta saturación — Java 21

## Concepto

Sondeo lineal de capacidad fija sin borrado ni límite previo del 70%. A y B ocupan índices distintos módulo dos; C colisiona con A pero no encuentra espacio.

## Bottom-up

1. `HashAbierto.java` — Arreglos de claves y valores, poner, buscar y cantidad.
2. `MainHashAbierto.java` — Insertar A,B, actualizar A, buscar X y rechazar C.

## Top-down

1. `MainHashAbierto.java` — Bosquejar el uso y resultado: Insertar A,B, actualizar A, buscar X y rechazar C.
2. `HashAbierto.java` — Arreglos de claves y valores, poner, buscar y cantidad.
3. `MainHashAbierto.java` — Completar el cliente y verificar.

Los bocetos pueden no compilar hasta completar dependencias. Los tipos internos permanecen en su archivo original.

## Híbrido

1. Reconstruir una operación mínima y probarla en una copia.
2. Completar las operaciones e invariantes.
3. Ejecutar el cliente original y contrastar los resultados.

## Comprobación

Desde PowerShell en una copia de esta carpeta, con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out HashAbierto.java MainHashAbierto.java
java -cp out codetrace.practica.estructuras.hashabierto.MainHashAbierto
```

Si falla javac, no ejecutes el cliente.

Salida esperada:

```text
Tabla llena controlada
```

## Reto

Probar A y C con la tabla inicialmente vacía para observar una colisión resuelta.

Esta guía se consulta, no se mecanografía.
