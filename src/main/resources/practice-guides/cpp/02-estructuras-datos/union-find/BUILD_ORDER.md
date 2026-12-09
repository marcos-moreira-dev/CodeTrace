# Union-Find — C++20

## Concepto

Compresión de caminos y unión por tamaño. No representa rutas. El constructor reserva vectores antes de comprobar n; usar tamaños positivos razonables.

## Bottom-up

1. `UnionFind.hpp` — Vectores padre y tamanio, raiz, unir, conectados y componentes.
2. `main.cpp` — Unir 0-1 y 1-2, repetir 0-2 y comprobar tres componentes.

## Top-down

1. `main.cpp` — Bosquejar el resultado y las operaciones requeridas: Unir 0-1 y 1-2, repetir 0-2 y comprobar tres componentes.
2. `UnionFind.hpp` — Vectores padre y tamanio, raiz, unir, conectados y componentes.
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
Componentes: 3
```

Esta guía se consulta, no se mecanografía.
