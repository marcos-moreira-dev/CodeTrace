# Árbol binario de búsqueda — Java 21

## Concepto

Los menores van a la izquierda y los mayores a la derecha. Ignora duplicados; ofrece búsqueda e inorden, sin balanceo. El costo depende de la altura.

## Bottom-up

1. `ArbolBusqueda.java` — Nodo, insertar recursivo, contiene y recorridoInorden.
2. `MainArbol.java` — Insertar 8,3,10,1,6,14,4,7 y consultar 6 y 2.

## Top-down

1. `MainArbol.java` — Bosquejar el uso y resultado: Insertar 8,3,10,1,6,14,4,7 y consultar 6 y 2.
2. `ArbolBusqueda.java` — Nodo, insertar recursivo, contiene y recorridoInorden.
3. `MainArbol.java` — Completar el cliente y verificar.

Los bocetos pueden no compilar hasta completar dependencias. Los tipos internos permanecen en su archivo original.

## Híbrido

1. Reconstruir una operación mínima y probarla en una copia.
2. Completar las operaciones e invariantes.
3. Ejecutar el cliente original y contrastar los resultados.

## Comprobación

Desde PowerShell en una copia de esta carpeta, con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out ArbolBusqueda.java MainArbol.java
java -cp out codetrace.practica.bst.MainArbol
```

Si falla javac, no ejecutes el cliente.

Salida esperada:

```text
[1, 3, 4, 6, 7, 8, 10, 14]
Existe 6: true
Existe 2: false
```

## Reto

Comparar inserciones ascendentes con AVL.

Esta guía se consulta, no se mecanografía.
