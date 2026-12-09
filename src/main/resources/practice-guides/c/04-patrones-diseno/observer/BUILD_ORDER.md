# Observer mediante punteros a funciones — C

## Concepto

Un centro de eventos mantiene callbacks de suscriptores. Publicar llama a los registrados con el mismo mensaje. El ejemplo es síncrono y admite hasta ocho callbacks; no utiliza hilos, persistencia ni mensajería externa.

## Bottom-up

1. `Observer.h` — Declarar notificar_fn, CentroEventos y las operaciones.
2. `Observer.c` — Registrar callbacks dentro del límite y recorrerlos al publicar.
3. `main.c` — Definir mostrar, registrar y publicar.

## Top-down

1. `main.c` — Bosquejar registro y publicación.
2. `Observer.h` — Declarar el contrato de los callbacks.
3. `Observer.c` — Implementar almacenamiento y notificación.
4. `main.c` — Completar el cliente.

El bosquejo inicial puede no ejecutarse o compilar hasta completar sus colaboradores.

## Híbrido

1. Registrar un callback en un centro inicializado a cero.
2. Publicar el mensaje y comprobar su salida.
3. En una copia, añadir otro suscriptor y observar la invocación síncrona.

## Comprobación

Desde la carpeta de una copia: `gcc -std=c11 -Wall -Wextra main.c Observer.c -o observer` y `./observer`. C17 también admite las construcciones de este ejemplo. En Windows ajusta el nombre del ejecutable.

Salida esperada:

```text
Evento: Factura 001
```

Trabaja en una copia de los archivos de referencia. Esta guía se consulta, no se mecanografía.
