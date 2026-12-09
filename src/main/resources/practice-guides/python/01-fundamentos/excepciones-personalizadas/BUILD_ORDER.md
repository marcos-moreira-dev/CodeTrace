# Excepciones de dominio — Python

## Concepto

Un inventario no admite existencias negativas. StockInsuficienteError comunica cantidades solicitadas y disponibles; una operación rechazada conserva el estado.

## Bottom-up

1. `inventario.py` — Definir StockInsuficienteError e Inventario, validar cantidad y despachar.
2. `main.py` — Despachar 2 de 5 y rechazar una solicitud de 10 sin modificar el saldo.

## Top-down

1. `main.py` — Bosquejar el cliente: Despachar 2 de 5 y rechazar una solicitud de 10 sin modificar el saldo.
2. `inventario.py` — Definir StockInsuficienteError e Inventario, validar cantidad y despachar.
3. `main.py` — Completar las importaciones y comprobar el contrato.

Los bosquejos pueden no ejecutarse hasta completar las dependencias. No es necesario separar clases o funciones internas en archivos adicionales.

## Híbrido y comprobación

1. Reconstruir un contrato mínimo del módulo y probarlo con un cliente pequeño.
2. Completar el comportamiento: Despachar 2 de 5 y rechazar una solicitud de 10 sin modificar el saldo.
3. Desde una copia de esta carpeta, ejecutar `python -B main.py` con Python 3.12 y contrastar las aserciones y la salida (sin generar __pycache__).

Resultado esperado:

```text
Rechazo: Solicitadas=10, disponibles=3
```

## Reto

Probar una solicitud de cero y distinguir ValueError de StockInsuficienteError.

Trabaja en una copia. Esta guía se consulta, no se mecanografía.
