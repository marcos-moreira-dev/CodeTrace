# Búsqueda de rangos — C++20

## Concepto

Sobre vector ascendente, lower devuelve primera posición >= objetivo y upper primera > objetivo. No se ordena la entrada.

## Bottom-up

1. `LimitesOrdenados.hpp` — Declarar lowerBound y upperBound.
2. `LimitesOrdenados.cpp` — Implementar ambos bucles binarios con intervalo semiabierto.
3. `main.cpp` — Buscar 3 y 4 en [1,3,3,3,5,9].

## Top-down

1. `main.cpp` — Bosquejar el resultado y las operaciones requeridas: Buscar 3 y 4 en [1,3,3,3,5,9].
2. `LimitesOrdenados.hpp` — Declarar lowerBound y upperBound.
3. `LimitesOrdenados.cpp` — Implementar ambos bucles binarios con intervalo semiabierto.
4. `main.cpp` — Completar el cliente y comprobar.

## Híbrido

1. Definir el contrato mínimo y reconstruir una operación en una copia.
2. Completar las operaciones y comprobar el cliente original.
3. Revisar el resultado y los invariantes del ejemplo.

## Comprobación

Desde una copia de la carpeta, con g++ 13+ y C++20:

```sh
g++ -std=c++20 -Wall -Wextra -Werror LimitesOrdenados.cpp main.cpp -o ejemplo
./ejemplo
```

El comando enumera cada unidad de traducción una sola vez. Los .hpp se incluyen desde las unidades .cpp; el enlazador reúne sus definiciones. En Windows con MinGW compatible, usa `-o ejemplo.exe` y ejecuta `.\ejemplo.exe`.

El orden de escritura no es el de compilación. Los bocetos pueden no compilar hasta completar sus colaboradores.

Resultado esperado:

```text
Valor 3: [1, 4)
Insertar 4 en indice: 4
```

Esta guía se consulta, no se mecanografía.
