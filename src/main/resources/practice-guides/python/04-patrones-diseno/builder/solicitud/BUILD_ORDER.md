# Builder — Python

## Concepto

Un constructor gradual reúne ruta, método y cabeceras; construir valida y devuelve una dataclass congelada con cabeceras inmutables. No realiza una petición HTTP.

## Bottom-up

1. `solicitud.py` — Definir Solicitud y SolicitudBuilder con métodos fluidos y construir.
2. `main.py` — Construir POST /facturas con una cabecera.

## Top-down

1. `main.py` — Bosquejar el cliente: Construir POST /facturas con una cabecera.
2. `solicitud.py` — Definir Solicitud y SolicitudBuilder con métodos fluidos y construir.
3. `main.py` — Completar las importaciones y comprobar el contrato.

Los bosquejos pueden no ejecutarse hasta completar las dependencias. No es necesario separar clases o funciones internas en archivos adicionales.

## Híbrido y comprobación

1. Reconstruir un contrato mínimo del módulo y probarlo con un cliente pequeño.
2. Completar el comportamiento: Construir POST /facturas con una cabecera.
3. Desde una copia de esta carpeta, ejecutar `python -B main.py` con Python 3.12 y contrastar las aserciones y la salida (sin generar __pycache__).

Resultado esperado:

```text
POST /facturas (1 cabecera)
```

## Reto

Probar una ruta sin barra inicial; distinguir validación mínima de un cliente HTTP completo.

Trabaja en una copia. Esta guía se consulta, no se mecanografía.
