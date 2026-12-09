# Composite — C++20

## Concepto

La carpeta posee hijos mediante unique_ptr y suma bytes() por polimorfismo. Rechaza hijos nulos y ciclos directos; presupone una jerarquía acíclica, no un explorador de disco.

## Bottom-up

1. `Elementos.hpp` — Declarar Elemento, Archivo y Carpeta.
2. `Elementos.cpp` — Implementar validaciones, propiedad de hijos y suma recursiva.
3. `main.cpp` — Construir proyecto/src con tamaños 120,80,20.

## Top-down

1. `main.cpp` — Bosquejar el resultado y las operaciones requeridas: Construir proyecto/src con tamaños 120,80,20.
2. `Elementos.hpp` — Declarar Elemento, Archivo y Carpeta.
3. `Elementos.cpp` — Implementar validaciones, propiedad de hijos y suma recursiva.
4. `main.cpp` — Completar el cliente y comprobar.

## Híbrido

1. Definir el contrato mínimo y reconstruir una operación en una copia.
2. Completar las operaciones y comprobar el cliente original.
3. Revisar el resultado y los invariantes del ejemplo.

## Comprobación

Desde una copia de la carpeta, con g++ 13+ y C++20:

```sh
g++ -std=c++20 -Wall -Wextra -Werror Elementos.cpp main.cpp -o ejemplo
./ejemplo
```

El comando enumera cada unidad de traducción una sola vez. Los .hpp se incluyen desde las unidades .cpp; el enlazador reúne sus definiciones. En Windows con MinGW compatible, usa `-o ejemplo.exe` y ejecuta `.\ejemplo.exe`.

El orden de escritura no es el de compilación. Los bocetos pueden no compilar hasta completar sus colaboradores.

Resultado esperado:

```text
Bytes: 220
```

Esta guía se consulta, no se mecanografía.
