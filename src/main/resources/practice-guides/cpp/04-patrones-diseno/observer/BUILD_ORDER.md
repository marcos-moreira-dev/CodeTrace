# Observer — C++20

## Concepto

El centro no posee observadores. Deben vivir mientras puedan recibir notificaciones; no existe desuscripción ni concurrencia. Consola se define en el cliente.

## Bottom-up

1. `IObservador.hpp` — Declarar contrato actualizar.
2. `CentroEventos.hpp` — Implementar registro y publicación sobre punteros observadores.
3. `main.cpp` — Definir Consola, registrar y publicar Factura 001.

## Top-down

1. `main.cpp` — Bosquejar el resultado y las operaciones requeridas: Definir Consola, registrar y publicar Factura 001.
2. `IObservador.hpp` — Declarar contrato actualizar.
3. `CentroEventos.hpp` — Implementar registro y publicación sobre punteros observadores.
4. `main.cpp` — Completar el cliente y comprobar.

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
Factura 001
```

Esta guía se consulta, no se mecanografía.
