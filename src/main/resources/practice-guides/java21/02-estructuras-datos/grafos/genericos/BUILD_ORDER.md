# Grafo genérico — Java 21

## Concepto

Vertice<T> tiene identidad por id estable, independiente del dato. El grafo dirigido ponderado usa mapas de mapas y rechaza lazos y pesos no finitos. Admite pesos negativos; no calcula caminos.

## Bottom-up

1. `Vertice.java` — Definir identidad, equals y hashCode de Vertice.
2. `GrafoGenerico.java` — Definir adyacencias, conectar, vecinos, vertices y aristas.
3. `MainGrafoGenerico.java` — Modelar tres servidores de una CDN y comprobar identidad con otro objeto de igual id.

## Top-down

1. `MainGrafoGenerico.java` — Bosquejar el uso y resultado: Modelar tres servidores de una CDN y comprobar identidad con otro objeto de igual id.
2. `GrafoGenerico.java` — Definir adyacencias, conectar, vecinos, vertices y aristas.
3. `Vertice.java` — Definir identidad, equals y hashCode de Vertice.
4. `MainGrafoGenerico.java` — Completar el cliente y verificar.

Los bocetos pueden no compilar hasta completar dependencias. Los tipos internos permanecen en su archivo original.

## Híbrido

1. Reconstruir una operación mínima y probarla en una copia.
2. Completar las operaciones e invariantes.
3. Ejecutar el cliente original y contrastar los resultados.

## Comprobación

Desde PowerShell en una copia de esta carpeta, con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out Vertice.java GrafoGenerico.java MainGrafoGenerico.java
java -cp out codetrace.practica.grafosgenericos.MainGrafoGenerico
```

Si falla javac, no ejecutes el cliente.

Salida esperada:

```text
Vértices: 3
Latencias desde GYE: {UIO [Servidor[region=Quito, ip=10.0.0.2]]=12.0, CUE [Servidor[region=Cuenca, ip=10.0.0.3]]=18.0}
```

## Reto

Explicar por qué cambia el dato sin cambiar la identidad lógica.

Esta guía se consulta, no se mecanografía.
