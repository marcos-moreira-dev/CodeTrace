# Abstract Factory — Python

## Concepto

Una familia visual entrega botón y diálogo del mismo tema. Los Protocol expresan contratos estructurales; Texto es la implementación común de las representaciones textuales.

## Bottom-up

1. `familias.py` — Definir Boton, Dialogo, Fabrica, Texto, Claro y Oscuro.
2. `main.py` — Consumir ambos productos mediante pantalla(fabrica) y comparar temas.

## Top-down

1. `main.py` — Bosquejar el cliente: Consumir ambos productos mediante pantalla(fabrica) y comparar temas.
2. `familias.py` — Definir Boton, Dialogo, Fabrica, Texto, Claro y Oscuro.
3. `main.py` — Completar las importaciones y comprobar el contrato.

Los bosquejos pueden no ejecutarse hasta completar las dependencias. No es necesario separar clases o funciones internas en archivos adicionales.

## Híbrido y comprobación

1. Reconstruir un contrato mínimo del módulo y probarlo con un cliente pequeño.
2. Completar el comportamiento: Consumir ambos productos mediante pantalla(fabrica) y comparar temas.
3. Desde una copia de esta carpeta, ejecutar `python -B main.py` con Python 3.12 y contrastar las aserciones y la salida (sin generar __pycache__).

Resultado esperado:

```text
[ OK ] / Ventana clara
< OK > / Ventana oscura
```

## Reto

Añadir una familia de alto contraste en una copia; no es una interfaz gráfica real.

Trabaja en una copia. Esta guía se consulta, no se mecanografía.
