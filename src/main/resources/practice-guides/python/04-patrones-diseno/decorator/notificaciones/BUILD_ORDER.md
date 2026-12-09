# Decorator — Python

## Concepto

Un envoltorio conserva el contrato enviar y añade un prefijo antes de delegar al notificador interno. Es composición de objetos, no la sintaxis @decorador de Python.

## Bottom-up

1. `decorator_objetos.py` — Definir Notificador, Consola y ConPrefijo.
2. `main.py` — Envolver Consola con [INFO] y enviar Proceso terminado.

## Top-down

1. `main.py` — Bosquejar el cliente: Envolver Consola con [INFO] y enviar Proceso terminado.
2. `decorator_objetos.py` — Definir Notificador, Consola y ConPrefijo.
3. `main.py` — Completar las importaciones y comprobar el contrato.

Los bosquejos pueden no ejecutarse hasta completar las dependencias. No es necesario separar clases o funciones internas en archivos adicionales.

## Híbrido y comprobación

1. Reconstruir un contrato mínimo del módulo y probarlo con un cliente pequeño.
2. Completar el comportamiento: Envolver Consola con [INFO] y enviar Proceso terminado.
3. Desde una copia de esta carpeta, ejecutar `python -B main.py` con Python 3.12 y contrastar las aserciones y la salida (sin generar __pycache__).

Resultado esperado:

```text
Mensaje: [INFO] Proceso terminado
```

## Reto

Encadenar dos prefijos y predecir la salida.

Trabaja en una copia. Esta guía se consulta, no se mecanografía.
