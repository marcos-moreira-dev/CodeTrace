# Deque — C++20

## Concepto

La implementación envuelve std::deque; no construye nodos propios ni presupone memoria contigua.

## Bottom-up

1. `DequeCurso.hpp` — DequeCurso<T>, insertarPrimero, insertarUltimo, quitarPrimero y quitarUltimo.
2. `main.cpp` — Insertar B, A al inicio y C al final; retirar A,C,B.

## Top-down

1. `main.cpp` — Bosquejar el resultado y las operaciones requeridas: Insertar B, A al inicio y C al final; retirar A,C,B.
2. `DequeCurso.hpp` — DequeCurso<T>, insertarPrimero, insertarUltimo, quitarPrimero y quitarUltimo.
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
Deque correcta
```

Esta guía se consulta, no se mecanografía.
