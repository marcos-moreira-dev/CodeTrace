# Builder — C++20

## Concepto

El producto posee copias independientes de strings y vector, pero sus campos públicos son mutables. No ejecuta una petición HTTP.

## Bottom-up

1. `Solicitud.hpp` — Declarar Solicitud y SolicitudBuilder.
2. `Solicitud.cpp` — Implementar métodos fluidos y validación de construir.
3. `main.cpp` — Construir POST /facturas con una cabecera.

## Top-down

1. `main.cpp` — Bosquejar el resultado y las operaciones requeridas: Construir POST /facturas con una cabecera.
2. `Solicitud.hpp` — Declarar Solicitud y SolicitudBuilder.
3. `Solicitud.cpp` — Implementar métodos fluidos y validación de construir.
4. `main.cpp` — Completar el cliente y comprobar.

## Híbrido

1. Definir el contrato mínimo y reconstruir una operación en una copia.
2. Completar las operaciones y comprobar el cliente original.
3. Revisar el resultado y los invariantes del ejemplo.

## Comprobación

Desde una copia de la carpeta, con g++ 13+ y C++20:

```sh
g++ -std=c++20 -Wall -Wextra -Werror Solicitud.cpp main.cpp -o ejemplo
./ejemplo
```

El comando enumera cada unidad de traducción una sola vez. Los .hpp se incluyen desde las unidades .cpp; el enlazador reúne sus definiciones. En Windows con MinGW compatible, usa `-o ejemplo.exe` y ejecuta `.\ejemplo.exe`.

El orden de escritura no es el de compilación. Los bocetos pueden no compilar hasta completar sus colaboradores.

Resultado esperado:

```text
POST /facturas (1 cabecera)
```

Esta guía se consulta, no se mecanografía.
