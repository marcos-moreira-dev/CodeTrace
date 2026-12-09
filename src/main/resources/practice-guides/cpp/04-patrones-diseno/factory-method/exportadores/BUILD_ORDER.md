# Factory Method — C++20

## Concepto

Creador fija preparar y delega crear a la subclase. El producto tiene propiedad exclusiva y destructor virtual; no equivale a una fábrica simple.

## Bottom-up

1. `Exportadores.hpp` — Declarar Exportador, Creador y CreadorTexto.
2. `Exportadores.cpp` — Implementar producto concreto y preparar/crear.
3. `main.cpp` — Preparar Factura 001 y comprobar la salida.

## Top-down

1. `main.cpp` — Bosquejar el resultado y las operaciones requeridas: Preparar Factura 001 y comprobar la salida.
2. `Exportadores.hpp` — Declarar Exportador, Creador y CreadorTexto.
3. `Exportadores.cpp` — Implementar producto concreto y preparar/crear.
4. `main.cpp` — Completar el cliente y comprobar.

## Híbrido

1. Definir el contrato mínimo y reconstruir una operación en una copia.
2. Completar las operaciones y comprobar el cliente original.
3. Revisar el resultado y los invariantes del ejemplo.

## Comprobación

Desde una copia de la carpeta, con g++ 13+ y C++20:

```sh
g++ -std=c++20 -Wall -Wextra -Werror Exportadores.cpp main.cpp -o ejemplo
./ejemplo
```

El comando enumera cada unidad de traducción una sola vez. Los .hpp se incluyen desde las unidades .cpp; el enlazador reúne sus definiciones. En Windows con MinGW compatible, usa `-o ejemplo.exe` y ejecuta `.\ejemplo.exe`.

El orden de escritura no es el de compilación. Los bocetos pueden no compilar hasta completar sus colaboradores.

Resultado esperado:

```text
TXT: Factura 001
```

Esta guía se consulta, no se mecanografía.
