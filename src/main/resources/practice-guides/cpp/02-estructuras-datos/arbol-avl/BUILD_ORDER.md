# Árbol AVL — C++20

## Concepto

unique_ptr expresa propiedad exclusiva de subárboles. Las rotaciones transfieren propiedad con std::move y restauran el balance. La API no ofrece búsqueda pública.

## Bottom-up

1. `ArbolAVL.hpp` — Nodo, altura, actualizar, rotarDerecha, rotarIzquierda, agregar, inorden y validar.
2. `main.cpp` — Insertar 1..15 y comprobar orden y altura.

## Top-down

1. `main.cpp` — Bosquejar el resultado y las operaciones requeridas: Insertar 1..15 y comprobar orden y altura.
2. `ArbolAVL.hpp` — Nodo, altura, actualizar, rotarDerecha, rotarIzquierda, agregar, inorden y validar.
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
Altura AVL: 4
```

Esta guía se consulta, no se mecanografía.
