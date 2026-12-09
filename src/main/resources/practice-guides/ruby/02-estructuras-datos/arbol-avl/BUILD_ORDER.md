# Árbol AVL — Ruby 3.3

## Concepto

La diferencia de alturas debe estar entre -1 y 1. Las rotaciones conservan el orden; no se expone búsqueda pública.

## Bottom-up

1. `avl.rb` — ArbolAVL, Nodo como Struct, altura, actualizar, rotaciones, insertar, inorden y validar.
2. `main.rb` — Insertar 1..15 y verificar inorden y altura.

## Top-down

1. `main.rb` — Bosquejar el uso del colaborador: Insertar 1..15 y verificar inorden y altura.
2. `avl.rb` — Definir e implementar los métodos necesarios: ArbolAVL, Nodo como Struct, altura, actualizar, rotaciones, insertar, inorden y validar.
3. `main.rb` — Completar require_relative y verificar el recorrido original.

## Híbrido

1. Reconstruir una operación mínima del modelo y probarla en una copia.
2. Completar los métodos requeridos por el cliente.
3. Ejecutar el cliente original.

## Comprobación

Desde una copia de esta carpeta, con Ruby 3.3:

```sh
ruby -c avl.rb
ruby -c main.rb
ruby main.rb
```

No requiere gemas externas. Los primeros comandos comprueban sintaxis; los bocetos top-down pueden no ejecutarse hasta completar colaboradores. require_relative resuelve la ruta respecto al archivo que carga el módulo.

Resultado esperado:

```text
Altura AVL: 4
```

Esta guía se consulta, no se mecanografía.
