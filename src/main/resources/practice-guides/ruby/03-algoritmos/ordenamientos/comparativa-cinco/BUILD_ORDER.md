# Cinco ordenamientos — Ruby 3.3

## Concepto

Cinco métodos modifican Array in-place. Las pruebas comprueban orden y casos límite, no tiempo ni estabilidad.

## Bottom-up

1. `ordenamientos.rb` — Módulo Ordenamientos: insercion, burbuja, mezcla, heap y rapido.
2. `main.rb` — Ejecutar cada método mediante Method#call sobre la misma entrada, vacíos y repetidos.

## Top-down

1. `main.rb` — Bosquejar el uso del colaborador: Ejecutar cada método mediante Method#call sobre la misma entrada, vacíos y repetidos.
2. `ordenamientos.rb` — Definir e implementar los métodos necesarios: Módulo Ordenamientos: insercion, burbuja, mezcla, heap y rapido.
3. `main.rb` — Completar require_relative y verificar el recorrido original.

## Híbrido

1. Reconstruir una operación mínima del modelo y probarla en una copia.
2. Completar los métodos requeridos por el cliente.
3. Ejecutar el cliente original.

## Comprobación

Desde una copia de esta carpeta, con Ruby 3.3:

```sh
ruby -c ordenamientos.rb
ruby -c main.rb
ruby main.rb
```

No requiere gemas externas. Los primeros comandos comprueban sintaxis; los bocetos top-down pueden no ejecutarse hasta completar colaboradores. require_relative resuelve la ruta respecto al archivo que carga el módulo.

Resultado esperado:

Cada método imprime [1, 2, 3, 5, 7, 8, 9], con su nombre.

Esta guía se consulta, no se mecanografía.
