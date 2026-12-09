# Excepción de inventario — Ruby 3.3

## Concepto

Un rechazo por stock insuficiente conserva el saldo. StockInsuficiente deriva de StandardError y lleva solicitado y disponible; las cantidades inválidas lanzan ArgumentError.

## Bottom-up

1. `inventario.rb` — StockInsuficiente, Inventario, despachar y attr_reader.
2. `main.rb` — Despachar 2 de 5, rechazar 10 y verificar saldo 3.

## Top-down

1. `main.rb` — Bosquejar el uso del colaborador: Despachar 2 de 5, rechazar 10 y verificar saldo 3.
2. `inventario.rb` — Definir e implementar los métodos necesarios: StockInsuficiente, Inventario, despachar y attr_reader.
3. `main.rb` — Completar require_relative y verificar el recorrido original.

## Híbrido

1. Reconstruir una operación mínima del modelo y probarla en una copia.
2. Completar los métodos requeridos por el cliente.
3. Ejecutar el cliente original.

## Comprobación

Desde una copia de esta carpeta, con Ruby 3.3:

```sh
ruby -c inventario.rb
ruby -c main.rb
ruby main.rb
```

No requiere gemas externas. Los primeros comandos comprueban sintaxis; los bocetos top-down pueden no ejecutarse hasta completar colaboradores. require_relative resuelve la ruta respecto al archivo que carga el módulo.

Resultado esperado:

```text
Solicitado 10, disponible 3
```

Esta guía se consulta, no se mecanografía.
