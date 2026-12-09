# Matriz y lista de adyacencia — Java 21

## Concepto

Ambas representan grafos simples sin pesos, dirigidos o no. La matriz requiere O(V²) memoria y consulta O(1); la lista usa O(V+E) memoria y consulta O(grado). Son implementaciones independientes.

## Bottom-up

1. `ListaAdyacencia.java` — Definir lista, conectar, vecinos y tieneArista.
2. `MatrizAdyacencia.java` — Definir matriz, conectar, tieneArista y vertices.
3. `MainRepresentaciones.java` — Construir ambas representaciones con las aristas 0-1,0-2,2-3,3-4; comparar consultas.

## Top-down

1. `MainRepresentaciones.java` — Bosquejar el uso y resultado: Construir ambas representaciones con las aristas 0-1,0-2,2-3,3-4; comparar consultas.
2. `MatrizAdyacencia.java` — Definir matriz, conectar, tieneArista y vertices.
3. `ListaAdyacencia.java` — Definir lista, conectar, vecinos y tieneArista.
4. `MainRepresentaciones.java` — Completar el cliente y verificar.

Los bocetos pueden no compilar hasta completar dependencias. Los tipos internos permanecen en su archivo original.

## Híbrido

1. Reconstruir una operación mínima y probarla en una copia.
2. Completar las operaciones e invariantes.
3. Ejecutar el cliente original y contrastar los resultados.

## Comprobación

Desde PowerShell en una copia de esta carpeta, con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out ListaAdyacencia.java MatrizAdyacencia.java MainRepresentaciones.java
java -cp out codetrace.practica.grafosrepresentaciones.MainRepresentaciones
```

Si falla javac, no ejecutes el cliente.

Salida esperada:

```text
Matriz 0-2: true
Lista 0-2: true
Vecinos de 2: [0, 3]
```

## Reto

El diagrama usa un grafo ilustrativo de tres vértices, no la instancia de cinco vértices del cliente.

Esta guía se consulta, no se mecanografía.

## Diagrama explicativo

![Estructura del ejemplo](estructura.svg)
