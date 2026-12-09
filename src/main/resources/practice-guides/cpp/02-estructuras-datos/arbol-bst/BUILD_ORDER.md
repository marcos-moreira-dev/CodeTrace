# Árbol binario de búsqueda — C++20

## Concepto

Los hijos pertenecen a cada nodo mediante unique_ptr. No hay balanceo ni búsqueda pública; las claves iguales no se insertan.

## Bottom-up

1. `ArbolBST.hpp` — Declarar Nodo, insertar e inorden.
2. `arbol_bst.cpp` — Definir inserción y recorrido recursivos.
3. `main.cpp` — Insertar 8,3,10,1,6,4,7 y verificar orden.

## Top-down

1. `main.cpp` — Bosquejar el resultado y las operaciones requeridas: Insertar 8,3,10,1,6,4,7 y verificar orden.
2. `ArbolBST.hpp` — Declarar Nodo, insertar e inorden.
3. `arbol_bst.cpp` — Definir inserción y recorrido recursivos.
4. `main.cpp` — Completar el cliente y comprobar.

## Híbrido

1. Definir el contrato mínimo y reconstruir una operación en una copia.
2. Completar las operaciones y comprobar el cliente original.
3. Revisar el resultado y los invariantes del ejemplo.

## Comprobación

Desde una copia de la carpeta, con g++ 13+ y C++20:

```sh
g++ -std=c++20 -Wall -Wextra -Werror arbol_bst.cpp main.cpp -o ejemplo
./ejemplo
```

El comando enumera cada unidad de traducción una sola vez. Los .hpp se incluyen desde las unidades .cpp; el enlazador reúne sus definiciones. En Windows con MinGW compatible, usa `-o ejemplo.exe` y ejecuta `.\ejemplo.exe`.

El orden de escritura no es el de compilación. Los bocetos pueden no compilar hasta completar sus colaboradores.

Resultado esperado:

```text
1 3 4 6 7 8 10
```

Esta guía se consulta, no se mecanografía.
