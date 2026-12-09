# Lista doble — C++20

## Concepto

El enlace siguiente posee al nodo mediante unique_ptr; anterior y ultimo observan. Retirar al final libera el nodo sin recorrer la lista.

## Bottom-up

1. `ListaDoble.hpp` — Nodo, primero, ultimo, agregarFinal, quitarFinal, adelante y atras.
2. `main.cpp` — Agregar 2,3,5, comprobar ambos recorridos y retirar 5.

## Top-down

1. `main.cpp` — Bosquejar el resultado y las operaciones requeridas: Agregar 2,3,5, comprobar ambos recorridos y retirar 5.
2. `ListaDoble.hpp` — Nodo, primero, ultimo, agregarFinal, quitarFinal, adelante y atras.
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
Lista doble OK
```

Esta guía se consulta, no se mecanografía.
