# Command — Ruby 3.3

## Concepto

El objeto comando conserva una copia del texto previo del editor. El historial LIFO reside en el cliente.

## Bottom-up

1. `comandos.rb` — Editor, AgregarTexto, ejecutar y deshacer.
2. `main.rb` — Agregar Hola y mundo y deshacer el último comando.

## Top-down

1. `main.rb` — Bosquejar el uso del colaborador: Agregar Hola y mundo y deshacer el último comando.
2. `comandos.rb` — Definir e implementar los métodos necesarios: Editor, AgregarTexto, ejecutar y deshacer.
3. `main.rb` — Completar require_relative y verificar el recorrido original.

## Híbrido

1. Reconstruir una operación mínima del modelo y probarla en una copia.
2. Completar los métodos requeridos por el cliente.
3. Ejecutar el cliente original.

## Comprobación

Desde una copia de esta carpeta, con Ruby 3.3:

```sh
ruby -c comandos.rb
ruby -c main.rb
ruby main.rb
```

No requiere gemas externas. Los primeros comandos comprueban sintaxis; los bocetos top-down pueden no ejecutarse hasta completar colaboradores. require_relative resuelve la ruta respecto al archivo que carga el módulo.

Resultado esperado:

```text
Hola
```

Esta guía se consulta, no se mecanografía.
