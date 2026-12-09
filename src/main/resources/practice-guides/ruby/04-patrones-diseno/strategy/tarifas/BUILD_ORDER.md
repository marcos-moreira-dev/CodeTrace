# Strategy — Ruby 3.3

## Concepto

Facturador recibe comportamiento como bloque convertido en Proc. Valida subtotal no negativo y presencia de estrategia, no el resultado; no es cálculo fiscal.

## Bottom-up

1. `estrategias.rb` — Facturador.cobrar y llamada a estrategia.
2. `main.rb` — Pasar dos bloques, normal y descuento, sobre 100.

## Top-down

1. `main.rb` — Bosquejar el uso del colaborador: Pasar dos bloques, normal y descuento, sobre 100.
2. `estrategias.rb` — Definir e implementar los métodos necesarios: Facturador.cobrar y llamada a estrategia.
3. `main.rb` — Completar require_relative y verificar el recorrido original.

## Híbrido

1. Reconstruir una operación mínima del modelo y probarla en una copia.
2. Completar los métodos requeridos por el cliente.
3. Ejecutar el cliente original.

## Comprobación

Desde una copia de esta carpeta, con Ruby 3.3:

```sh
ruby -c estrategias.rb
ruby -c main.rb
ruby main.rb
```

No requiere gemas externas. Los primeros comandos comprueban sintaxis; los bocetos top-down pueden no ejecutarse hasta completar colaboradores. require_relative resuelve la ruta respecto al archivo que carga el módulo.

Resultado esperado:

```text
Normal=100; descuento=90.0
```

Esta guía se consulta, no se mecanografía.
