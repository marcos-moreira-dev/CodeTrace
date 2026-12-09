# Grafo ponderado — Ruby 3.3

## Concepto

Hash de listas de aristas dirigidas con peso finito. vecinos duplica la lista, no cada Struct; no calcula rutas ni añade inversas.

## Bottom-up

1. `grafo.rb` — GrafoPonderado, Arista, conectar y vecinos.
2. `main.rb` — Construir GYE→UIO 12.0, GYE→CUE 18.0, UIO→CUE 8.0; comprobar CUE sin salidas.

## Top-down

1. `main.rb` — Bosquejar el uso del colaborador: Construir GYE→UIO 12.0, GYE→CUE 18.0, UIO→CUE 8.0; comprobar CUE sin salidas.
2. `grafo.rb` — Definir e implementar los métodos necesarios: GrafoPonderado, Arista, conectar y vecinos.
3. `main.rb` — Completar require_relative y verificar el recorrido original.

## Híbrido

1. Reconstruir una operación mínima del modelo y probarla en una copia.
2. Completar los métodos requeridos por el cliente.
3. Ejecutar el cliente original.

## Comprobación

Desde una copia de esta carpeta, con Ruby 3.3:

```sh
ruby -c grafo.rb
ruby -c main.rb
ruby main.rb
```

No requiere gemas externas. Los primeros comandos comprueban sintaxis; los bocetos top-down pueden no ejecutarse hasta completar colaboradores. require_relative resuelve la ruta respecto al archivo que carga el módulo.

Resultado esperado:

Se imprimen dos Struct Arista con destino UIO y CUE y pesos 12.0 y 18.0.

Esta guía se consulta, no se mecanografía.
