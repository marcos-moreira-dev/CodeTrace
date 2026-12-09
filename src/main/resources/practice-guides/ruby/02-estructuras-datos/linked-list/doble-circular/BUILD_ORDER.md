# Lista doble circular — Ruby 3.3

## Concepto

Anterior y siguiente cierran el anillo. El recorrido en cualquier sentido se limita a cantidad.

## Bottom-up

1. `lista.rb` — ListaDobleCircular, Nodo, agregar y valores.
2. `main.rb` — Agregar 2,3,5 y verificar ambos recorridos.

## Top-down

1. `main.rb` — Bosquejar el uso del colaborador: Agregar 2,3,5 y verificar ambos recorridos.
2. `lista.rb` — Definir e implementar los métodos necesarios: ListaDobleCircular, Nodo, agregar y valores.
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
[2, 3, 5]
```

Esta guía se consulta, no se mecanografía.
