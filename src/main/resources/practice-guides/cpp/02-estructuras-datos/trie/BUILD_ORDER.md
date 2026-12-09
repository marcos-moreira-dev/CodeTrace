# Trie — C++20

## Concepto

map<char,unique_ptr<Nodo>> posee subárboles. Se recorren bytes de string_view, no grafemas Unicode. Las búsquedas en map agregan un factor logarítmico respecto al número de hijos.

## Bottom-up

1. `Trie.hpp` — Nodo, map de hijos, nodo, insertar, contiene y prefijo.
2. `main.cpp` — Insertar casa y casco; distinguir cas de palabra completa.

## Top-down

1. `main.cpp` — Bosquejar el resultado y las operaciones requeridas: Insertar casa y casco; distinguir cas de palabra completa.
2. `Trie.hpp` — Nodo, map de hijos, nodo, insertar, contiene y prefijo.
3. `main.cpp` — Completar el cliente y comprobar.

## Híbrido

1. Definir el contrato mínimo y reconstruir una operación en una copia.
2. Completar las operaciones y comprobar el cliente original.
3. Revisar el resultado y los invariantes del ejemplo.

## Comprobación

Desde una copia de la carpeta, con g++ 13+ y C++20:

```sh
g++ -std=c++20 -Wall -Wextra -Werror main.cpp -o ejemplo
./ejemplo
```

El comando enumera cada unidad de traducción una sola vez. Las definiciones necesarias están en los encabezados incluidos por main.cpp; no se compilan los .hpp como ejecutables independientes. En Windows con MinGW compatible, usa `-o ejemplo.exe` y ejecuta `.\ejemplo.exe`.

El orden de escritura no es el de compilación. Los bocetos pueden no compilar hasta completar sus colaboradores.

Resultado esperado:

```text
Trie de prefijos OK
```

Esta guía se consulta, no se mecanografía.
