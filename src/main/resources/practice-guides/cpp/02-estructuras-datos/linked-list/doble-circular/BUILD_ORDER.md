# Lista doble circular — C++20

## Concepto

Los enlaces forman un anillo bidireccional no propietario. Un vector de unique_ptr conserva la propiedad. Topología y ciclo de vida son conceptos distintos.

## Bottom-up

1. `ListaDobleCircular.hpp` — Nodo con anterior y siguiente, almacenamiento, agregar y valores.
2. `main.cpp` — Agregar 2,3,5 y verificar ambos sentidos.

## Top-down

1. `main.cpp` — Bosquejar el resultado y las operaciones requeridas: Agregar 2,3,5 y verificar ambos sentidos.
2. `ListaDobleCircular.hpp` — Nodo con anterior y siguiente, almacenamiento, agregar y valores.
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
Doble circular OK
```

Esta guía se consulta, no se mecanografía.
