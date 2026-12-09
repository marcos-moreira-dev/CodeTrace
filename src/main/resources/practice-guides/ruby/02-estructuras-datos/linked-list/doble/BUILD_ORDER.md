# Lista doble — Ruby 3.3

## Concepto

Dos enlaces por nodo y dos extremos permiten eliminar al final sin recorrer toda la lista. No implementa inserción al principio.

## Bottom-up

1. `lista.rb` — ListaDoble, Nodo, agregar_final, quitar_final y valores.
2. `main.rb` — Agregar A,B,C, comprobar ambas direcciones y retirar C.

## Top-down

1. `main.rb` — Bosquejar el uso del colaborador: Agregar A,B,C, comprobar ambas direcciones y retirar C.
2. `lista.rb` — Definir e implementar los métodos necesarios: ListaDoble, Nodo, agregar_final, quitar_final y valores.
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
["A", "B"]
```

Esta guía se consulta, no se mecanografía.
