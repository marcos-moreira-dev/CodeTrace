# Command y deshacer — Python

## Concepto

Un comando encapsula una edición y recuerda el texto anterior. El cliente conserva un historial LIFO; Editor recibe la modificación. No son órdenes del sistema operativo.

## Bottom-up

1. `comandos.py` — Definir Comando, Editor y AgregarTexto con ejecutar y deshacer.
2. `main.py` — Agregar Hola y mundo, deshacer el último comando.

## Top-down

1. `main.py` — Bosquejar el cliente: Agregar Hola y mundo, deshacer el último comando.
2. `comandos.py` — Definir Comando, Editor y AgregarTexto con ejecutar y deshacer.
3. `main.py` — Completar las importaciones y comprobar el contrato.

Los bosquejos pueden no ejecutarse hasta completar las dependencias. No es necesario separar clases o funciones internas en archivos adicionales.

## Híbrido y comprobación

1. Reconstruir un contrato mínimo del módulo y probarlo con un cliente pequeño.
2. Completar el comportamiento: Agregar Hola y mundo, deshacer el último comando.
3. Desde una copia de esta carpeta, ejecutar `python -B main.py` con Python 3.12 y contrastar las aserciones y la salida (sin generar __pycache__).

Resultado esperado:

```text
Hola
```

## Reto

Deshacer los dos comandos en orden inverso y verificar texto vacío.

Trabaja en una copia. Esta guía se consulta, no se mecanografía.
