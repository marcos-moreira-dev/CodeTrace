# Árbol binario de búsqueda — Ruby 3.3

## Concepto

Las claves menores van a la izquierda, las mayores a la derecha. No hay balanceo ni búsqueda pública; se ofrece inserción y recorrido.

## Bottom-up

1. `arbol_bst.rb` — Nodo, Arbol, insertar_en, insertar e inorden.
2. `main.rb` — Insertar 8,3,10,1,6,4 y comprobar recorrido.

## Top-down

1. `main.rb` — Bosquejar el uso del colaborador: Insertar 8,3,10,1,6,4 y comprobar recorrido.
2. `arbol_bst.rb` — Definir e implementar los métodos necesarios: Nodo, Arbol, insertar_en, insertar e inorden.
3. `main.rb` — Completar require_relative y verificar el recorrido original.

## Híbrido

1. Reconstruir una operación mínima del modelo y probarla en una copia.
2. Completar los métodos requeridos por el cliente.
3. Ejecutar el cliente original.

## Comprobación

Desde una copia de esta carpeta, con Ruby 3.3:

```sh
ruby -c arbol_bst.rb
ruby -c main.rb
ruby main.rb
```

No requiere gemas externas. Los primeros comandos comprueban sintaxis; los bocetos top-down pueden no ejecutarse hasta completar colaboradores. require_relative resuelve la ruta respecto al archivo que carga el módulo.

Resultado esperado:

```text
[1, 3, 4, 6, 8, 10]
```

Esta guía se consulta, no se mecanografía.
