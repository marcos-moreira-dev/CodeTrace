# Cola circular — Java 21

## Concepto

FIFO en arreglo fijo. inicio y siguiente avanzan módulo capacidad; cantidad distingue lleno y vacío. No se desplazan elementos.

## Bottom-up

1. `ColaCircular.java` — Constructor, datos, índices, cantidad, encolar y desencolar.
2. `MainColaCircular.java` — Llenar 10,20,30; retirar 10; insertar 40; vaciar 20,30,40.

## Top-down

1. `MainColaCircular.java` — Bosquejar el uso y resultado: Llenar 10,20,30; retirar 10; insertar 40; vaciar 20,30,40.
2. `ColaCircular.java` — Constructor, datos, índices, cantidad, encolar y desencolar.
3. `MainColaCircular.java` — Completar el cliente y verificar.

Los bocetos pueden no compilar hasta completar dependencias. Los tipos internos permanecen en su archivo original.

## Híbrido

1. Reconstruir una operación mínima y probarla en una copia.
2. Completar las operaciones e invariantes.
3. Ejecutar el cliente original y contrastar los resultados.

## Comprobación

Desde PowerShell en una copia de esta carpeta, con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out ColaCircular.java MainColaCircular.java
java -cp out MainColaCircular
```

Si falla javac, no ejecutes el cliente.

Salida esperada:

```text
FIFO y wrap-around verificados
```

## Reto

Trazar los índices tras cada operación; comprobar lleno y vacío.

Esta guía se consulta, no se mecanografía.

## Diagrama explicativo

![Estructura del ejemplo](estructura.svg)
