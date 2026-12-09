# Búsqueda de rangos — Ruby 3.3

## Concepto

lower devuelve el primer valor >= objetivo y upper el primero > objetivo sobre arreglo ascendente. El intervalo es semiabierto; no se ordena la entrada.

## Bottom-up

1. `limites.rb` — Módulo LimitesOrdenados con module_function, lower y upper.
2. `main.rb` — Buscar 3 y 4 en [1,3,3,3,5,9].

## Top-down

1. `main.rb` — Bosquejar el uso del colaborador: Buscar 3 y 4 en [1,3,3,3,5,9].
2. `limites.rb` — Definir e implementar los métodos necesarios: Módulo LimitesOrdenados con module_function, lower y upper.
3. `main.rb` — Completar require_relative y verificar el recorrido original.

## Híbrido

1. Reconstruir una operación mínima del modelo y probarla en una copia.
2. Completar los métodos requeridos por el cliente.
3. Ejecutar el cliente original.

## Comprobación

Desde una copia de esta carpeta, con Ruby 3.3:

```sh
ruby -c limites.rb
ruby -c main.rb
ruby main.rb
```

No requiere gemas externas. Los primeros comandos comprueban sintaxis; los bocetos top-down pueden no ejecutarse hasta completar colaboradores. require_relative resuelve la ruta respecto al archivo que carga el módulo.

Resultado esperado:

```text
Valor 3: [1, 4)
Insertar 4 en indice: 4
```

Esta guía se consulta, no se mecanografía.
