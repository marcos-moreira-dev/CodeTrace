# Observer — Python

## Concepto

El emisor mantiene callbacks, evita suscripciones duplicadas y recorre una instantánea al actualizar. La desuscripción modifica las notificaciones futuras.

## Bottom-up

1. `observador.py` — Definir Emisor, suscribir, desuscribir y actualizar.
2. `main.py` — Registrar 42, desuscribir y actualizar 99 sin agregarlo al historial.

## Top-down

1. `main.py` — Bosquejar el cliente: Registrar 42, desuscribir y actualizar 99 sin agregarlo al historial.
2. `observador.py` — Definir Emisor, suscribir, desuscribir y actualizar.
3. `main.py` — Completar las importaciones y comprobar el contrato.

Los bosquejos pueden no ejecutarse hasta completar las dependencias. No es necesario separar clases o funciones internas en archivos adicionales.

## Híbrido y comprobación

1. Reconstruir un contrato mínimo del módulo y probarlo con un cliente pequeño.
2. Completar el comportamiento: Registrar 42, desuscribir y actualizar 99 sin agregarlo al historial.
3. Desde una copia de esta carpeta, ejecutar `python -B main.py` con Python 3.12 y contrastar las aserciones y la salida (sin generar __pycache__).

Resultado esperado:

```text
Observer y desuscripción verificados
```

## Reto

Añadir dos callbacks y observar el orden de notificación.

Trabaja en una copia. Esta guía se consulta, no se mecanografía.
