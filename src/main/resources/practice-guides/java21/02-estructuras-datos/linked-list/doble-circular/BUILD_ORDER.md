# Lista doble circular — Java 21

## Concepto

Anterior y siguiente cierran un anillo. El recorrido termina por cantidad, no por null.

## Bottom-up

1. `ListaDobleCircular.java` — Nodo doble, ultimo, cantidad, agregar, adelante y atras.
2. `MainListaDobleCircular.java` — Agregar 2,3,5 y comprobar ambos sentidos.

## Top-down

1. `MainListaDobleCircular.java` — Bosquejar el uso y resultado: Agregar 2,3,5 y comprobar ambos sentidos.
2. `ListaDobleCircular.java` — Nodo doble, ultimo, cantidad, agregar, adelante y atras.
3. `MainListaDobleCircular.java` — Completar el cliente y verificar.

Los bocetos pueden no compilar hasta completar dependencias. Los tipos internos permanecen en su archivo original.

## Híbrido

1. Reconstruir una operación mínima y probarla en una copia.
2. Completar las operaciones e invariantes.
3. Ejecutar el cliente original y contrastar los resultados.

## Comprobación

Desde PowerShell en una copia de esta carpeta, con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out ListaDobleCircular.java MainListaDobleCircular.java
java -cp out codetrace.practica.estructuras.listadoblecircular.MainListaDobleCircular
```

Si falla javac, no ejecutes el cliente.

Salida esperada:

```text
[2, 3, 5] / [5, 3, 2]
```

## Reto

Trazar los cuatro enlaces modificados al insertar.

Esta guía se consulta, no se mecanografía.

## Diagrama explicativo

![Estructura del ejemplo](estructura.svg)
