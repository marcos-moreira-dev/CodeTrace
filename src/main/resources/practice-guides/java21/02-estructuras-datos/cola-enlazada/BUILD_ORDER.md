# Cola enlazada — Java 21

## Concepto

FIFO por nodos con extremos primero y ultimo. Al retirar el último nodo ambos vuelven a null.

## Bottom-up

1. `ColaEnlazada.java` — Nodo, extremos, encolar, desencolar y cantidad.
2. `MainColaEnlazada.java` — Encolar A,B, vaciar y reutilizar con C.

## Top-down

1. `MainColaEnlazada.java` — Bosquejar el uso y resultado: Encolar A,B, vaciar y reutilizar con C.
2. `ColaEnlazada.java` — Nodo, extremos, encolar, desencolar y cantidad.
3. `MainColaEnlazada.java` — Completar el cliente y verificar.

Los bocetos pueden no compilar hasta completar dependencias. Los tipos internos permanecen en su archivo original.

## Híbrido

1. Reconstruir una operación mínima y probarla en una copia.
2. Completar las operaciones e invariantes.
3. Ejecutar el cliente original y contrastar los resultados.

## Comprobación

Desde PowerShell en una copia de esta carpeta, con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out ColaEnlazada.java MainColaEnlazada.java
java -cp out codetrace.practica.estructuras.colaenlazada.MainColaEnlazada
```

Si falla javac, no ejecutes el cliente.

Salida esperada:

```text
FIFO enlazada OK
```

## Reto

Comprobar extracción vacía.

Esta guía se consulta, no se mecanografía.
