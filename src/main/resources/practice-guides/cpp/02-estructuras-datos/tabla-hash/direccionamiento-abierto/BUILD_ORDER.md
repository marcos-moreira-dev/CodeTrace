# Hash abierto — C++20

## Concepto

Sondeo lineal de capacidad fija. optional distingue ausencia de un valor válido; no hay borrado ni redimensionamiento. Dos claves y dos celdas no garantizan una colisión.

## Bottom-up

1. `HashAbierto.hpp` — Entrada, vector de optional, indice, poner, buscar y cantidad.
2. `main.cpp` — Insertar A,B, actualizar A, buscar Z y rechazar C por saturación.

## Top-down

1. `main.cpp` — Bosquejar el resultado y las operaciones requeridas: Insertar A,B, actualizar A, buscar Z y rechazar C por saturación.
2. `HashAbierto.hpp` — Entrada, vector de optional, indice, poner, buscar y cantidad.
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
Tabla llena controlada
```

Esta guía se consulta, no se mecanografía.
