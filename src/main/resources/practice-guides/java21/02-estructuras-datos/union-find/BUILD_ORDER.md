# Union-Find — Java 21

## Concepto

Compresión de caminos y unión por tamaño mantienen conjuntos disjuntos. No reconstruye rutas; presupone índices válidos.

## Bottom-up

1. `UnionFind.java` — Padres, tamaños, representante, unir, conectados y componentes.
2. `MainUnionFind.java` — Unir 0-1 y 1-2; repetir 0-2 y comprobar tres componentes.

## Top-down

1. `MainUnionFind.java` — Bosquejar el uso y resultado: Unir 0-1 y 1-2; repetir 0-2 y comprobar tres componentes.
2. `UnionFind.java` — Padres, tamaños, representante, unir, conectados y componentes.
3. `MainUnionFind.java` — Completar el cliente y verificar.

Los bocetos pueden no compilar hasta completar dependencias. Los tipos internos permanecen en su archivo original.

## Híbrido

1. Reconstruir una operación mínima y probarla en una copia.
2. Completar las operaciones e invariantes.
3. Ejecutar el cliente original y contrastar los resultados.

## Comprobación

Desde PowerShell en una copia de esta carpeta, con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out UnionFind.java MainUnionFind.java
java -cp out codetrace.practica.estructuras.unionfind.MainUnionFind
```

Si falla javac, no ejecutes el cliente.

Salida esperada:

```text
Componentes: 3
```

## Reto

Distinguir representantes de aristas del grafo.

Esta guía se consulta, no se mecanografía.
