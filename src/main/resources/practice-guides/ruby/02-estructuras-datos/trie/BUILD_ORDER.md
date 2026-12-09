# Trie — Ruby 3.3

## Concepto

Hash de hijos por each_char, con marca terminal para distinguir palabra de prefijo. La unidad de recorrido depende de la codificación de la cadena.

## Bottom-up

1. `trie.rb` — Trie, Nodo, insertar, buscar, contiene y prefijo.
2. `main.rb` — Insertar casa y casco, comprobar cas como prefijo y cama ausente.

## Top-down

1. `main.rb` — Bosquejar el uso del colaborador: Insertar casa y casco, comprobar cas como prefijo y cama ausente.
2. `trie.rb` — Definir e implementar los métodos necesarios: Trie, Nodo, insertar, buscar, contiene y prefijo.
3. `main.rb` — Completar require_relative y verificar el recorrido original.

## Híbrido

1. Reconstruir una operación mínima del modelo y probarla en una copia.
2. Completar los métodos requeridos por el cliente.
3. Ejecutar el cliente original.

## Comprobación

Desde una copia de esta carpeta, con Ruby 3.3:

```sh
ruby -c trie.rb
ruby -c main.rb
ruby main.rb
```

No requiere gemas externas. Los primeros comandos comprueban sintaxis; los bocetos top-down pueden no ejecutarse hasta completar colaboradores. require_relative resuelve la ruta respecto al archivo que carga el módulo.

Resultado esperado:

```text
Trie correcto
```

Esta guía se consulta, no se mecanografía.
