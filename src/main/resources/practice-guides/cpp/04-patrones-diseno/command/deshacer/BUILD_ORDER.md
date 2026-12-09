# Command — C++20

## Concepto

El historial posee comandos mediante unique_ptr; cada comando observa un Editor& que debe seguir vivo. optional conserva el estado previo.

## Bottom-up

1. `Comandos.hpp` — Declarar Comando, Editor y AgregarTexto.
2. `Comandos.cpp` — Implementar edición, captura del estado y restauración.
3. `main.cpp` — Agregar Hola y mundo y deshacer la última acción.

## Top-down

1. `main.cpp` — Bosquejar el resultado y las operaciones requeridas: Agregar Hola y mundo y deshacer la última acción.
2. `Comandos.hpp` — Declarar Comando, Editor y AgregarTexto.
3. `Comandos.cpp` — Implementar edición, captura del estado y restauración.
4. `main.cpp` — Completar el cliente y comprobar.

## Híbrido

1. Definir el contrato mínimo y reconstruir una operación en una copia.
2. Completar las operaciones y comprobar el cliente original.
3. Revisar el resultado y los invariantes del ejemplo.

## Comprobación

Desde una copia de la carpeta, con g++ 13+ y C++20:

```sh
g++ -std=c++20 -Wall -Wextra -Werror Comandos.cpp main.cpp -o ejemplo
./ejemplo
```

El comando enumera cada unidad de traducción una sola vez. Los .hpp se incluyen desde las unidades .cpp; el enlazador reúne sus definiciones. En Windows con MinGW compatible, usa `-o ejemplo.exe` y ejecuta `.\ejemplo.exe`.

El orden de escritura no es el de compilación. Los bocetos pueden no compilar hasta completar sus colaboradores.

Resultado esperado:

```text
Hola
```

Esta guía se consulta, no se mecanografía.
