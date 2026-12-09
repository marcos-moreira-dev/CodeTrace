# Pila LIFO — C++20

## Concepto

vector almacena valores y crece amortizadamente; std::move permite transferir valores. No existe un .cpp auxiliar en esta unidad.

## Bottom-up

1. `Pila.hpp` — Pila<T>, vector, apilar, desapilar y cantidad.
2. `main.cpp` — Apilar A,B,C, retirar C y B; comprobar cantidad 1.

## Top-down

1. `main.cpp` — Bosquejar el resultado y las operaciones requeridas: Apilar A,B,C, retirar C y B; comprobar cantidad 1.
2. `Pila.hpp` — Pila<T>, vector, apilar, desapilar y cantidad.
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
Pila LIFO correcta
```

Esta guía se consulta, no se mecanografía.
