# Adapter — Ruby 3.3

## Concepto

El dominio requiere Celsius y el proveedor entrega Fahrenheit. AdaptadorCelsius traduce por composición; el contrato es implícito.

## Bottom-up

1. `sensores.rb` — TermometroLegado y AdaptadorCelsius.celsius.
2. `main.rb` — Convertir 77.0 Fahrenheit y comprobar 25.0.

## Top-down

1. `main.rb` — Bosquejar el uso del colaborador: Convertir 77.0 Fahrenheit y comprobar 25.0.
2. `sensores.rb` — Definir e implementar los métodos necesarios: TermometroLegado y AdaptadorCelsius.celsius.
3. `main.rb` — Completar require_relative y verificar el recorrido original.

## Híbrido

1. Reconstruir una operación mínima del modelo y probarla en una copia.
2. Completar los métodos requeridos por el cliente.
3. Ejecutar el cliente original.

## Comprobación

Desde una copia de esta carpeta, con Ruby 3.3:

```sh
ruby -c sensores.rb
ruby -c main.rb
ruby main.rb
```

No requiere gemas externas. Los primeros comandos comprueban sintaxis; los bocetos top-down pueden no ejecutarse hasta completar colaboradores. require_relative resuelve la ruta respecto al archivo que carga el módulo.

Resultado esperado:

```text
Celsius: 25.0
```

Esta guía se consulta, no se mecanografía.
