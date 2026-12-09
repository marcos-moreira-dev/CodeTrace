# Lista doble — Java 21

## Concepto

Dos referencias por nodo permiten insertar por ambos extremos y retirar al final en O(1). No hay acceso aleatorio por índice.

## Bottom-up

1. `ListaDoble.java` — Nodo, extremos, agregarPrimero, agregarUltimo, quitarUltimo, cantidad, adelante y atras.
2. `MainListaDoble.java` — Agregar A y B al final y Z al inicio; comprobar ambos sentidos y retirar B.

## Top-down

1. `MainListaDoble.java` — Bosquejar el uso y resultado: Agregar A y B al final y Z al inicio; comprobar ambos sentidos y retirar B.
2. `ListaDoble.java` — Nodo, extremos, agregarPrimero, agregarUltimo, quitarUltimo, cantidad, adelante y atras.
3. `MainListaDoble.java` — Completar el cliente y verificar.

Los bocetos pueden no compilar hasta completar dependencias. Los tipos internos permanecen en su archivo original.

## Híbrido

1. Reconstruir una operación mínima y probarla en una copia.
2. Completar las operaciones e invariantes.
3. Ejecutar el cliente original y contrastar los resultados.

## Comprobación

Desde PowerShell en una copia de esta carpeta, con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out ListaDoble.java MainListaDoble.java
java -cp out codetrace.practica.estructuras.listadoble.MainListaDoble
```

Si falla javac, no ejecutes el cliente.

Salida esperada:

```text
Adelante: [Z, A]
Atrás: [A, Z]
```

## Reto

En una copia vaciar completamente y volver a insertar; el cliente original no prueba esa transición.

Esta guía se consulta, no se mecanografía.

## Diagrama explicativo

![Estructura del ejemplo](estructura.svg)
