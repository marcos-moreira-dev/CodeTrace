# Tabla hash de carga limitada — Java 21

## Concepto

Direccionamiento abierto con sondeo lineal; limita nuevas claves al 70% de ocupación. No hay borrado ni redimensionamiento. FB y Ea comparten hashCode 2236.

## Bottom-up

1. `TablaHash.java` — Arreglos, cantidad, poner, obtener y tamaño.
2. `MainHash.java` — Insertar FB=10 y Ea=20; actualizar FB=15 y buscar otro.

## Top-down

1. `MainHash.java` — Bosquejar el uso y resultado: Insertar FB=10 y Ea=20; actualizar FB=15 y buscar otro.
2. `TablaHash.java` — Arreglos, cantidad, poner, obtener y tamaño.
3. `MainHash.java` — Completar el cliente y verificar.

Los bocetos pueden no compilar hasta completar dependencias. Los tipos internos permanecen en su archivo original.

## Híbrido

1. Reconstruir una operación mínima y probarla en una copia.
2. Completar las operaciones e invariantes.
3. Ejecutar el cliente original y contrastar los resultados.

## Comprobación

Desde PowerShell en una copia de esta carpeta, con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out TablaHash.java MainHash.java
java -cp out codetrace.practica.hash.MainHash
```

Si falla javac, no ejecutes el cliente.

Salida esperada:

```text
FB=15
Ea=20
Ausente=null
Claves distintas=2
```

## Reto

Con capacidad ocho, trazar cubetas 4 y 5; comprobar límite de carga.

Esta guía se consulta, no se mecanografía.

## Diagrama explicativo

![Estructura del ejemplo](estructura.svg)
