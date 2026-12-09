# Inserción binaria — C++20

## Concepto

Reducir comparaciones no elimina desplazamientos cuadráticos. Insertar después de claves iguales preserva estabilidad.

## Bottom-up

1. `InsercionBinaria.hpp` — Declarar insercionBinaria.
2. `InsercionBinaria.cpp` — Implementar búsqueda de límite superior, desplazamiento e inserción.
3. `main.cpp` — Ordenar 5,1,3,3,2 y ejecutar con vector vacío.

## Top-down

1. `main.cpp` — Bosquejar el resultado y las operaciones requeridas: Ordenar 5,1,3,3,2 y ejecutar con vector vacío.
2. `InsercionBinaria.hpp` — Declarar insercionBinaria.
3. `InsercionBinaria.cpp` — Implementar búsqueda de límite superior, desplazamiento e inserción.
4. `main.cpp` — Completar el cliente y comprobar.

## Híbrido

1. Definir el contrato mínimo y reconstruir una operación en una copia.
2. Completar las operaciones y comprobar el cliente original.
3. Revisar el resultado y los invariantes del ejemplo.

## Comprobación

Desde una copia de la carpeta, con g++ 13+ y C++20:

```sh
g++ -std=c++20 -Wall -Wextra -Werror InsercionBinaria.cpp main.cpp -o ejemplo
./ejemplo
```

El comando enumera cada unidad de traducción una sola vez. Los .hpp se incluyen desde las unidades .cpp; el enlazador reúne sus definiciones. En Windows con MinGW compatible, usa `-o ejemplo.exe` y ejecuta `.\ejemplo.exe`.

El orden de escritura no es el de compilación. Los bocetos pueden no compilar hasta completar sus colaboradores.

Resultado esperado:

```text
Insercion binaria: [1, 2, 3, 3, 5]
```

Esta guía se consulta, no se mecanografía.
