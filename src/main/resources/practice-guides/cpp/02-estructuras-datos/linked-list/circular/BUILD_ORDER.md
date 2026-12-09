# Lista circular simple — C++20

## Concepto

vector<unique_ptr<Nodo>> posee los nodos; los punteros crudos expresan el anillo sin poseer memoria. El recorrido se limita por tamaño, no por nullptr.

## Bottom-up

1. `ListaCircular.hpp` — Nodo, almacenamiento, ultimo, agregar, rotar y valores.
2. `main.cpp` — Agregar Ana,Luis,Mia, rotar y verificar orden.

## Top-down

1. `main.cpp` — Bosquejar el resultado y las operaciones requeridas: Agregar Ana,Luis,Mia, rotar y verificar orden.
2. `ListaCircular.hpp` — Nodo, almacenamiento, ultimo, agregar, rotar y valores.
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
Lista circular OK
```

Esta guía se consulta, no se mecanografía.
