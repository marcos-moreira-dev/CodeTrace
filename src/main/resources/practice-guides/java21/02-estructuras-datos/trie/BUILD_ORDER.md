# Trie — Java 21

## Concepto

Map<Character,Nodo> comparte prefijos por unidades UTF-16; fin distingue palabra completa de prefijo.

## Bottom-up

1. `Trie.java` — Nodo, raíz, insertar, nodo, contiene y comienzaCon.
2. `MainTrie.java` — Insertar casa y casco; comprobar cas como prefijo, no palabra.

## Top-down

1. `MainTrie.java` — Bosquejar el uso y resultado: Insertar casa y casco; comprobar cas como prefijo, no palabra.
2. `Trie.java` — Nodo, raíz, insertar, nodo, contiene y comienzaCon.
3. `MainTrie.java` — Completar el cliente y verificar.

Los bocetos pueden no compilar hasta completar dependencias. Los tipos internos permanecen en su archivo original.

## Híbrido

1. Reconstruir una operación mínima y probarla en una copia.
2. Completar las operaciones e invariantes.
3. Ejecutar el cliente original y contrastar los resultados.

## Comprobación

Desde PowerShell en una copia de esta carpeta, con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out Trie.java MainTrie.java
java -cp out codetrace.practica.estructuras.trie.MainTrie
```

Si falla javac, no ejecutes el cliente.

Salida esperada:

```text
Prefijo 'cas': true
```

## Reto

Dibujar las ramas compartidas y marcas terminales.

Esta guía se consulta, no se mecanografía.

## Diagrama explicativo

![Estructura del ejemplo](estructura.svg)
