# Tipos de grafos — Java 21

## Concepto

Orientación y ponderación son propiedades independientes. El grafo simple permite un peso por pareja y no admite lazos. DAG usa DFS de tres estados; componentes, bipartición y árbol se evalúan para no dirigidos.

## Bottom-up

1. `Orientacion.java` — Declarar DIRIGIDO y NO_DIRIGIDO.
2. `Grafo.java` — Definir adyacencias, validación, conteos, componentes, conexo, bipartito, completo, dag y arbol.
3. `MainTiposGrafo.java` — Construir DAG, introducir ciclo, construir árbol, añadir aislado y evaluar triángulo ponderado.

## Top-down

1. `MainTiposGrafo.java` — Bosquejar el uso y resultado: Construir DAG, introducir ciclo, construir árbol, añadir aislado y evaluar triángulo ponderado.
2. `Grafo.java` — Definir adyacencias, validación, conteos, componentes, conexo, bipartito, completo, dag y arbol.
3. `Orientacion.java` — Declarar DIRIGIDO y NO_DIRIGIDO.
4. `MainTiposGrafo.java` — Completar el cliente y verificar.

Los bocetos pueden no compilar hasta completar dependencias. Los tipos internos permanecen en su archivo original.

## Híbrido

1. Reconstruir una operación mínima y probarla en una copia.
2. Completar las operaciones e invariantes.
3. Ejecutar el cliente original y contrastar los resultados.

## Comprobación

Desde PowerShell en una copia de esta carpeta, con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out Orientacion.java Grafo.java MainTiposGrafo.java
java -cp out codetrace.practica.grafostipos.MainTiposGrafo
```

Si falla javac, no ejecutes el cliente.

Salida esperada:

```text
Dirigido acíclico (DAG): true
Después de introducir un ciclo: false
Árbol=true, bipartito=true, componentes=1
Tras agregar un vértice aislado, componentes=2
Triángulo completo=true, bipartito=false
```

## Reto

Distinguir DAG, árbol y conectividad fuerte.

Esta guía se consulta, no se mecanografía.
