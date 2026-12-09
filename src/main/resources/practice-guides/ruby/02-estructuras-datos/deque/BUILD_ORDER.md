# Deque — Ruby 3.3

## Concepto

La cola de doble extremo utiliza nodos dobles, no una envoltura de Array. Las cuatro operaciones cambian referencias de los extremos.

## Bottom-up

1. `deque.rb` — DequeCurso, Nodo, agregar_primero, agregar_ultimo, quitar_primero y quitar_ultimo.
2. `main.rb` — Insertar B, A por delante y C por detrás; retirar A,C,B.

## Top-down

1. `main.rb` — Bosquejar el uso del colaborador: Insertar B, A por delante y C por detrás; retirar A,C,B.
2. `deque.rb` — Definir e implementar los métodos necesarios: DequeCurso, Nodo, agregar_primero, agregar_ultimo, quitar_primero y quitar_ultimo.
3. `main.rb` — Completar require_relative y verificar el recorrido original.

## Híbrido

1. Reconstruir una operación mínima del modelo y probarla en una copia.
2. Completar los métodos requeridos por el cliente.
3. Ejecutar el cliente original.

## Comprobación

Desde una copia de esta carpeta, con Ruby 3.3:

```sh
ruby -c deque.rb
ruby -c main.rb
ruby main.rb
```

No requiere gemas externas. Los primeros comandos comprueban sintaxis; los bocetos top-down pueden no ejecutarse hasta completar colaboradores. require_relative resuelve la ruta respecto al archivo que carga el módulo.

Resultado esperado:

```text
["A", "C", "B"]
```

Esta guía se consulta, no se mecanografía.
