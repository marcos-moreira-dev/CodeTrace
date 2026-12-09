# Union-Find — Ruby 3.3

## Concepto

Compresión de caminos y unión por tamaño sobre índices válidos. El contador disminuye solo en una unión nueva; no reconstruye rutas.

## Bottom-up

1. `union_find.rb` — UnionFind, raiz, unir, conectados y componentes.
2. `main.rb` — Unir 0-1 y 1-2, repetir 0-2 y comprobar tres componentes.

## Top-down

1. `main.rb` — Bosquejar el uso del colaborador: Unir 0-1 y 1-2, repetir 0-2 y comprobar tres componentes.
2. `union_find.rb` — Definir e implementar los métodos necesarios: UnionFind, raiz, unir, conectados y componentes.
3. `main.rb` — Completar require_relative y verificar el recorrido original.

## Híbrido

1. Reconstruir una operación mínima del modelo y probarla en una copia.
2. Completar los métodos requeridos por el cliente.
3. Ejecutar el cliente original.

## Comprobación

Desde una copia de esta carpeta, con Ruby 3.3:

```sh
ruby -c union_find.rb
ruby -c main.rb
ruby main.rb
```

No requiere gemas externas. Los primeros comandos comprueban sintaxis; los bocetos top-down pueden no ejecutarse hasta completar colaboradores. require_relative resuelve la ruta respecto al archivo que carga el módulo.

Resultado esperado:

```text
Componentes: 3
```

Esta guía se consulta, no se mecanografía.
