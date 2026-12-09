# Abstract Factory — C++20

## Concepto

Cada fábrica crea dos productos relacionados mediante unique_ptr; los destructores virtuales permiten destrucción polimórfica. No es una interfaz gráfica real.

## Bottom-up

1. `Familias.hpp` — Declarar Boton, Dialogo, Fabrica y funciones de creación.
2. `Familias.cpp` — Implementar productos de texto y familias clara y oscura.
3. `main.cpp` — Invocar pantalla con ambas familias.

## Top-down

1. `main.cpp` — Bosquejar el resultado y las operaciones requeridas: Invocar pantalla con ambas familias.
2. `Familias.hpp` — Declarar Boton, Dialogo, Fabrica y funciones de creación.
3. `Familias.cpp` — Implementar productos de texto y familias clara y oscura.
4. `main.cpp` — Completar el cliente y comprobar.

## Híbrido

1. Definir el contrato mínimo y reconstruir una operación en una copia.
2. Completar las operaciones y comprobar el cliente original.
3. Revisar el resultado y los invariantes del ejemplo.

## Comprobación

Desde una copia de la carpeta, con g++ 13+ y C++20:

```sh
g++ -std=c++20 -Wall -Wextra -Werror Familias.cpp main.cpp -o ejemplo
./ejemplo
```

El comando enumera cada unidad de traducción una sola vez. Los .hpp se incluyen desde las unidades .cpp; el enlazador reúne sus definiciones. En Windows con MinGW compatible, usa `-o ejemplo.exe` y ejecuta `.\ejemplo.exe`.

El orden de escritura no es el de compilación. Los bocetos pueden no compilar hasta completar sus colaboradores.

Resultado esperado:

```text
[ OK ] / Ventana clara
< OK > / Ventana oscura
```

Esta guía se consulta, no se mecanografía.
