# Cola enlazada — C++20

## Concepto

FIFO por nodos: primero y siguiente poseen nodos, ultimo es observador no propietario. La última extracción restablece ultimo a nullptr.

## Bottom-up

1. `ColaEnlazada.hpp` — Nodo genérico, primero, ultimo, encolar, desencolar y vacia.
2. `main.cpp` — Encolar A,B, vaciar y reutilizar con C.

## Top-down

1. `main.cpp` — Bosquejar el resultado y las operaciones requeridas: Encolar A,B, vaciar y reutilizar con C.
2. `ColaEnlazada.hpp` — Nodo genérico, primero, ultimo, encolar, desencolar y vacia.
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
Cola enlazada OK
```

Esta guía se consulta, no se mecanografía.
