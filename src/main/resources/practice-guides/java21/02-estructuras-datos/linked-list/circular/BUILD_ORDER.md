# Lista circular simple — Java 21

## Concepto

El último apunta al primero. Rotar cambia el último, sin mover nodos; se recorre exactamente cantidad.

## Bottom-up

1. `ListaCircular.java` — Nodo, ultimo, cantidad, agregar, rotar y valores.
2. `MainListaCircular.java` — Comprobar vacía; insertar Ana,Luis,Mia y rotar.

## Top-down

1. `MainListaCircular.java` — Bosquejar el uso y resultado: Comprobar vacía; insertar Ana,Luis,Mia y rotar.
2. `ListaCircular.java` — Nodo, ultimo, cantidad, agregar, rotar y valores.
3. `MainListaCircular.java` — Completar el cliente y verificar.

Los bocetos pueden no compilar hasta completar dependencias. Los tipos internos permanecen en su archivo original.

## Híbrido

1. Reconstruir una operación mínima y probarla en una copia.
2. Completar las operaciones e invariantes.
3. Ejecutar el cliente original y contrastar los resultados.

## Comprobación

Desde PowerShell en una copia de esta carpeta, con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out ListaCircular.java MainListaCircular.java
java -cp out codetrace.practica.estructuras.listacircular.MainListaCircular
```

Si falla javac, no ejecutes el cliente.

Salida esperada:

```text
Turnos: [Luis, Mia, Ana]
```

## Reto

Dibujar los enlaces de uno y dos nodos.

Esta guía se consulta, no se mecanografía.
