# Grafo ponderado — C++20

## Concepto

unordered_map de vectores de aristas dirigidas; admite pesos finitos negativos y aristas repetidas. Vecinos devuelve una referencia const, no una copia. No calcula caminos.

## Bottom-up

1. `GrafoPonderado.hpp` — Arista, GrafoPonderado, conectar y vecinos.
2. `main.cpp` — Conectar GYE→UIO 12, GYE→CUE 18 y UIO→CUE 8; comprobar CUE sin salidas.

## Top-down

1. `main.cpp` — Bosquejar el resultado y las operaciones requeridas: Conectar GYE→UIO 12, GYE→CUE 18 y UIO→CUE 8; comprobar CUE sin salidas.
2. `GrafoPonderado.hpp` — Arista, GrafoPonderado, conectar y vecinos.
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
Arcos desde GYE: 2
```

Esta guía se consulta, no se mecanografía.
