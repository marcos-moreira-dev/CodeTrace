# Cola circular — Ruby 3.3

## Concepto

FIFO de capacidad fija: inicio y siguiente avanzan módulo capacidad; cantidad diferencia lleno y vacío. Al extraer se limpia la celda con nil.

## Bottom-up

1. `cola.rb` — ColaCircular, initialize, encolar y desencolar.
2. `main.rb` — Llenar con 10,20,30, retirar 10, insertar 40 y vaciar.

## Top-down

1. `main.rb` — Bosquejar el uso del colaborador: Llenar con 10,20,30, retirar 10, insertar 40 y vaciar.
2. `cola.rb` — Definir e implementar los métodos necesarios: ColaCircular, initialize, encolar y desencolar.
3. `main.rb` — Completar require_relative y verificar el recorrido original.

## Híbrido

1. Reconstruir una operación mínima del modelo y probarla en una copia.
2. Completar los métodos requeridos por el cliente.
3. Ejecutar el cliente original.

## Comprobación

Desde una copia de esta carpeta, con Ruby 3.3:

```sh
ruby -c cola.rb
ruby -c main.rb
ruby main.rb
```

No requiere gemas externas. Los primeros comandos comprueban sintaxis; los bocetos top-down pueden no ejecutarse hasta completar colaboradores. require_relative resuelve la ruta respecto al archivo que carga el módulo.

Resultado esperado:

```text
[20, 30, 40]
```

Esta guía se consulta, no se mecanografía.
