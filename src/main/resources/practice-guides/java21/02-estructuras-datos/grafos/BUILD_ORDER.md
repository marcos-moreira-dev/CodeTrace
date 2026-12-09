# Grafo dirigido sin pesos — Java 21

## Concepto

LinkedHashMap de listas salientes conserva orden de inserción. No agrega inversas ni duplica aristas; permite lazos. vecinos devuelve una copia inmutable.

## Bottom-up

1. `GrafoNoPonderado.java` — agregarVertice, conectar, vecinos y contiene.
2. `MainGrafo.java` — Construir A→B, A→C y B→D; consultar vecinos.

## Top-down

1. `MainGrafo.java` — Bosquejar el uso y resultado: Construir A→B, A→C y B→D; consultar vecinos.
2. `GrafoNoPonderado.java` — agregarVertice, conectar, vecinos y contiene.
3. `MainGrafo.java` — Completar el cliente y verificar.

Los bocetos pueden no compilar hasta completar dependencias. Los tipos internos permanecen en su archivo original.

## Híbrido

1. Reconstruir una operación mínima y probarla en una copia.
2. Completar las operaciones e invariantes.
3. Ejecutar el cliente original y contrastar los resultados.

## Comprobación

Desde PowerShell en una copia de esta carpeta, con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out GrafoNoPonderado.java MainGrafo.java
java -cp out codetrace.practica.grafo.MainGrafo
```

Si falla javac, no ejecutes el cliente.

Salida esperada:

```text
Vecinos de A: [B, C]
Vecinos de B: [D]
```

## Reto

Consultar D y distinguir representación de recorrido.

Esta guía se consulta, no se mecanografía.
