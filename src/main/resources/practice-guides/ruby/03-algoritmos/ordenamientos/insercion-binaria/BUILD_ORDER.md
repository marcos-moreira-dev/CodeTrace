# Inserción binaria — Ruby 3.3

## Concepto

Buscar el límite superior del prefijo reduce comparaciones; el desplazamiento sigue siendo cuadrático en peor caso. Insertar después de iguales conserva estabilidad.

## Bottom-up

1. `insercion_binaria.rb` — Módulo InsercionBinaria, ordenar: búsqueda, desplazamiento e inserción.
2. `main.rb` — Ordenar 5,1,3,3,2 y ejecutar también sobre arreglo vacío.

## Top-down

1. `main.rb` — Bosquejar el uso del colaborador: Ordenar 5,1,3,3,2 y ejecutar también sobre arreglo vacío.
2. `insercion_binaria.rb` — Definir e implementar los métodos necesarios: Módulo InsercionBinaria, ordenar: búsqueda, desplazamiento e inserción.
3. `main.rb` — Completar require_relative y verificar el recorrido original.

## Híbrido

1. Reconstruir una operación mínima del modelo y probarla en una copia.
2. Completar los métodos requeridos por el cliente.
3. Ejecutar el cliente original.

## Comprobación

Desde una copia de esta carpeta, con Ruby 3.3:

```sh
ruby -c insercion_binaria.rb
ruby -c main.rb
ruby main.rb
```

No requiere gemas externas. Los primeros comandos comprueban sintaxis; los bocetos top-down pueden no ejecutarse hasta completar colaboradores. require_relative resuelve la ruta respecto al archivo que carga el módulo.

Resultado esperado:

```text
Insercion binaria: [1, 2, 3, 3, 5]
```

Esta guía se consulta, no se mecanografía.
