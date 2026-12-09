# Árbol AVL — Java 21

## Concepto

El factor de balance es la altura izquierda menos la derecha. Las rotaciones restauran el rango [-1,1]; la referencia ofrece inserción, recorrido y validación, no búsqueda pública.

## Bottom-up

1. `ArbolAVL.java` — Nodo, altura, actualizar, balance, giros, insertar, inorden y validar.
2. `MainArbolAVL.java` — Insertar 1..15, comprobar orden, balance y altura.

## Top-down

1. `MainArbolAVL.java` — Bosquejar el uso y resultado: Insertar 1..15, comprobar orden, balance y altura.
2. `ArbolAVL.java` — Nodo, altura, actualizar, balance, giros, insertar, inorden y validar.
3. `MainArbolAVL.java` — Completar el cliente y verificar.

Los bocetos pueden no compilar hasta completar dependencias. Los tipos internos permanecen en su archivo original.

## Híbrido

1. Reconstruir una operación mínima y probarla en una copia.
2. Completar las operaciones e invariantes.
3. Ejecutar el cliente original y contrastar los resultados.

## Comprobación

Desde PowerShell en una copia de esta carpeta, con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out ArbolAVL.java MainArbolAVL.java
java -cp out codetrace.practica.estructuras.avl.MainArbolAVL
```

Si falla javac, no ejecutes el cliente.

Salida esperada:

```text
Altura del AVL: 4
```

## Reto

Trazar la rotación izquierda al insertar 1,2,3.

Esta guía se consulta, no se mecanografía.

## Diagrama explicativo

![Estructura del ejemplo](estructura.svg)
