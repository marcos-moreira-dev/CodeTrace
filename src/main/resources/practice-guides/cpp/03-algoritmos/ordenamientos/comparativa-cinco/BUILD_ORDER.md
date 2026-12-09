# Cinco ordenamientos — C++20

## Concepto

Los cinco métodos modifican el vector recibido; mezcla usa memoria auxiliar y rápido usa recursión. El cliente usa punteros a funciones y comprueba resultados, no complejidad o estabilidad.

## Bottom-up

1. `Ordenamientos.hpp` — Declarar las cinco operaciones en namespace Ordenamientos.
2. `Ordenamientos.cpp` — Implementar insercion, burbuja, mezcla, heap y rapido.
3. `main.cpp` — Ejecutar cada algoritmo sobre la misma entrada, vacío y repetidos.

## Top-down

1. `main.cpp` — Bosquejar el resultado y las operaciones requeridas: Ejecutar cada algoritmo sobre la misma entrada, vacío y repetidos.
2. `Ordenamientos.hpp` — Declarar las cinco operaciones en namespace Ordenamientos.
3. `Ordenamientos.cpp` — Implementar insercion, burbuja, mezcla, heap y rapido.
4. `main.cpp` — Completar el cliente y comprobar.

## Híbrido

1. Definir el contrato mínimo y reconstruir una operación en una copia.
2. Completar las operaciones y comprobar el cliente original.
3. Revisar el resultado y los invariantes del ejemplo.

## Comprobación

Desde una copia de la carpeta, con g++ 13+ y C++20:

```sh
g++ -std=c++20 -Wall -Wextra -Werror Ordenamientos.cpp main.cpp -o ejemplo
./ejemplo
```

El comando enumera cada unidad de traducción una sola vez. Los .hpp se incluyen desde las unidades .cpp; el enlazador reúne sus definiciones. En Windows con MinGW compatible, usa `-o ejemplo.exe` y ejecuta `.\ejemplo.exe`.

El orden de escritura no es el de compilación. Los bocetos pueden no compilar hasta completar sus colaboradores.

Resultado esperado:

Cada método imprime [1, 2, 3, 5, 7, 8, 9], precedido por su nombre.

Esta guía se consulta, no se mecanografía.
