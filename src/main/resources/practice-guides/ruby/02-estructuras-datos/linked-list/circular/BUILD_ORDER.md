# Lista circular simple — Ruby 3.3

## Concepto

El último enlaza al primero. Rotar cambia el último; el recorrido usa cantidad, no nil.

## Bottom-up

1. `lista.rb` — ListaCircular, Nodo, agregar, rotar y valores.
2. `main.rb` — Agregar Ana,Luis,Mia y rotar.

## Top-down

1. `main.rb` — Bosquejar el uso del colaborador: Agregar Ana,Luis,Mia y rotar.
2. `lista.rb` — Definir e implementar los métodos necesarios: ListaCircular, Nodo, agregar, rotar y valores.
3. `main.rb` — Completar require_relative y verificar el recorrido original.

## Híbrido

1. Reconstruir una operación mínima del modelo y probarla en una copia.
2. Completar los métodos requeridos por el cliente.
3. Ejecutar el cliente original.

## Comprobación

Desde una copia de esta carpeta, con Ruby 3.3:

```sh
ruby -c lista.rb
ruby -c main.rb
ruby main.rb
```

No requiere gemas externas. Los primeros comandos comprueban sintaxis; los bocetos top-down pueden no ejecutarse hasta completar colaboradores. require_relative resuelve la ruta respecto al archivo que carga el módulo.

Resultado esperado:

```text
["Luis", "Mia", "Ana"]
```

Esta guía se consulta, no se mecanografía.
