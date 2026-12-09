# Decorator — C++20

## Concepto

Prefijo posee otro Notificador con unique_ptr y conserva enviar(). El comentario de salida del cliente indica que no hay texto, pero Consola sí imprime el mensaje.

## Bottom-up

1. `Notificadores.hpp` — Declarar Notificador, Consola y Prefijo.
2. `decorator_notificaciones.cpp` — Implementar salida y delegación al notificador interno.
3. `main.cpp` — Enviar Conexión disponible con prefijo [INFO].

## Top-down

1. `main.cpp` — Bosquejar el resultado y las operaciones requeridas: Enviar Conexión disponible con prefijo [INFO].
2. `Notificadores.hpp` — Declarar Notificador, Consola y Prefijo.
3. `decorator_notificaciones.cpp` — Implementar salida y delegación al notificador interno.
4. `main.cpp` — Completar el cliente y comprobar.

## Híbrido

1. Definir el contrato mínimo y reconstruir una operación en una copia.
2. Completar las operaciones y comprobar el cliente original.
3. Revisar el resultado y los invariantes del ejemplo.

## Comprobación

Desde una copia de la carpeta, con g++ 13+ y C++20:

```sh
g++ -std=c++20 -Wall -Wextra -Werror decorator_notificaciones.cpp main.cpp -o ejemplo
./ejemplo
```

El comando enumera cada unidad de traducción una sola vez. Los .hpp se incluyen desde las unidades .cpp; el enlazador reúne sus definiciones. En Windows con MinGW compatible, usa `-o ejemplo.exe` y ejecuta `.\ejemplo.exe`.

El orden de escritura no es el de compilación. Los bocetos pueden no compilar hasta completar sus colaboradores.

Resultado esperado:

```text
[INFO] Conexión disponible
```

Esta guía se consulta, no se mecanografía.
