# Template Method — C++20

## Concepto

Ejecutar no es virtual y fija el flujo; encabezado y detalle son virtuales. El cliente usa referencias al tipo base.

## Bottom-up

1. `Reportes.hpp` — Declarar ProcesoReporte y especializaciones.
2. `Reportes.cpp` — Definir ejecutar, pie y pasos de texto y CSV.
3. `main.cpp` — Ejecutar ambos formatos con ventas y 15.

## Top-down

1. `main.cpp` — Bosquejar el resultado y las operaciones requeridas: Ejecutar ambos formatos con ventas y 15.
2. `Reportes.hpp` — Declarar ProcesoReporte y especializaciones.
3. `Reportes.cpp` — Definir ejecutar, pie y pasos de texto y CSV.
4. `main.cpp` — Completar el cliente y comprobar.

## Híbrido

1. Definir el contrato mínimo y reconstruir una operación en una copia.
2. Completar las operaciones y comprobar el cliente original.
3. Revisar el resultado y los invariantes del ejemplo.

## Comprobación

Desde una copia de la carpeta, con g++ 13+ y C++20:

```sh
g++ -std=c++20 -Wall -Wextra -Werror Reportes.cpp main.cpp -o ejemplo
./ejemplo
```

El comando enumera cada unidad de traducción una sola vez. Los .hpp se incluyen desde las unidades .cpp; el enlazador reúne sus definiciones. En Windows con MinGW compatible, usa `-o ejemplo.exe` y ejecuta `.\ejemplo.exe`.

El orden de escritura no es el de compilación. Los bocetos pueden no compilar hasta completar sus colaboradores.

Resultado esperado:

```text
== ventas ==
Total: 15
titulo,total
ventas,15
```

Esta guía se consulta, no se mecanografía.
