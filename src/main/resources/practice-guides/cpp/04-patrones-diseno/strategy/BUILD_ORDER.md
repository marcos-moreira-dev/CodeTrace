# Strategy — C++20

## Concepto

Polimorfismo para políticas intercambiables; las fábricas devuelven unique_ptr. La regla de descuento es 15%, no 10%; no hay un contexto facturador separado.

## Bottom-up

1. `estrategia.hpp` — Declarar Estrategia y funciones normal/descuento.
2. `estrategias.cpp` — Definir clases Normal y Descuento y funciones de creación.
3. `main.cpp` — Aplicar ambas políticas a 100.

## Top-down

1. `main.cpp` — Bosquejar el resultado y las operaciones requeridas: Aplicar ambas políticas a 100.
2. `estrategia.hpp` — Declarar Estrategia y funciones normal/descuento.
3. `estrategias.cpp` — Definir clases Normal y Descuento y funciones de creación.
4. `main.cpp` — Completar el cliente y comprobar.

## Híbrido

1. Definir el contrato mínimo y reconstruir una operación en una copia.
2. Completar las operaciones y comprobar el cliente original.
3. Revisar el resultado y los invariantes del ejemplo.

## Comprobación

Desde una copia de la carpeta, con g++ 13+ y C++20:

```sh
g++ -std=c++20 -Wall -Wextra -Werror estrategias.cpp main.cpp -o ejemplo
./ejemplo
```

El comando enumera cada unidad de traducción una sola vez. Los .hpp se incluyen desde las unidades .cpp; el enlazador reúne sus definiciones. En Windows con MinGW compatible, usa `-o ejemplo.exe` y ejecuta `.\ejemplo.exe`.

El orden de escritura no es el de compilación. Los bocetos pueden no compilar hasta completar sus colaboradores.

Resultado esperado:

```text
100
85
```

Esta guía se consulta, no se mecanografía.
