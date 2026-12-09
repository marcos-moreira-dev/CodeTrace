# Decorator — Ruby 3.3

## Concepto

ConPrefijo conserva enviar y delega a otro objeto. Es composición GoF, no Module#prepend.

## Bottom-up

1. `notificadores.rb` — Consola y ConPrefijo.
2. `main.rb` — Enviar Pedido confirmado con [INFO].

## Top-down

1. `main.rb` — Bosquejar el uso del colaborador: Enviar Pedido confirmado con [INFO].
2. `notificadores.rb` — Definir e implementar los métodos necesarios: Consola y ConPrefijo.
3. `main.rb` — Completar require_relative y verificar el recorrido original.

## Híbrido

1. Reconstruir una operación mínima del modelo y probarla en una copia.
2. Completar los métodos requeridos por el cliente.
3. Ejecutar el cliente original.

## Comprobación

Desde una copia de esta carpeta, con Ruby 3.3:

```sh
ruby -c notificadores.rb
ruby -c main.rb
ruby main.rb
```

No requiere gemas externas. Los primeros comandos comprueban sintaxis; los bocetos top-down pueden no ejecutarse hasta completar colaboradores. require_relative resuelve la ruta respecto al archivo que carga el módulo.

Resultado esperado:

```text
[INFO] Pedido confirmado
```

Esta guía se consulta, no se mecanografía.
