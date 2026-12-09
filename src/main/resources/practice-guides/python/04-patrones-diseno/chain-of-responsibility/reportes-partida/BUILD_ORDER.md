# Chain of Responsibility — Python

## Concepto

Los reportes ficticios de una partida se clasifican por categoría. El primer manejador compatible responde; si no coincide, delega al siguiente. La cadena puede terminar sin responsable.

## Bottom-up

1. `cadena.py` — Definir TipoEvento, EventoPartida, ManejadorEvento y sus tres especializaciones.
2. `main.py` — Enlazar objetivo, reconocimiento y equipamiento y probar cuatro categorías.

## Top-down

1. `main.py` — Bosquejar el cliente: Enlazar objetivo, reconocimiento y equipamiento y probar cuatro categorías.
2. `cadena.py` — Definir TipoEvento, EventoPartida, ManejadorEvento y sus tres especializaciones.
3. `main.py` — Completar las importaciones y comprobar el contrato.

Los bosquejos pueden no ejecutarse hasta completar las dependencias. No es necesario separar clases o funciones internas en archivos adicionales.

## Híbrido y comprobación

1. Reconstruir un contrato mínimo del módulo y probarlo con un cliente pequeño.
2. Completar el comportamiento: Enlazar objetivo, reconocimiento y equipamiento y probar cuatro categorías.
3. Desde una copia de esta carpeta, ejecutar `python -B main.py` con Python 3.12 y contrastar las aserciones y la salida (sin generar __pycache__).

Resultado esperado:

Tres reportes atendidos por su categoría y otro con «Sin responsable: señal desconocida».

## Reto

Cambiar el orden de manejadores en una copia y explicar cuándo importa.

Trabaja en una copia. Esta guía se consulta, no se mecanografía.
