# Observer con desuscripción — Ruby 3.3

## Concepto

El emisor guarda bloques asociados a tokens; desuscribir elimina por token. Actualizar recorre una instantánea de los valores y notifica síncronamente.

## Bottom-up

1. `observador.rb` — Emisor, suscribir, desuscribir y actualizar.
2. `main.rb` — Registrar 42, desuscribir y publicar 99; comprobar solo 42.

## Top-down

1. `main.rb` — Bosquejar el uso del colaborador: Registrar 42, desuscribir y publicar 99; comprobar solo 42.
2. `observador.rb` — Definir e implementar los métodos necesarios: Emisor, suscribir, desuscribir y actualizar.
3. `main.rb` — Completar require_relative y verificar el recorrido original.

## Híbrido

1. Reconstruir una operación mínima del modelo y probarla en una copia.
2. Completar los métodos requeridos por el cliente.
3. Ejecutar el cliente original.

## Comprobación

Desde una copia de esta carpeta, con Ruby 3.3:

```sh
ruby -c observador.rb
ruby -c main.rb
ruby main.rb
```

No requiere gemas externas. Los primeros comandos comprueban sintaxis; los bocetos top-down pueden no ejecutarse hasta completar colaboradores. require_relative resuelve la ruta respecto al archivo que carga el módulo.

Resultado esperado:

```text
[42]
```

Esta guía se consulta, no se mecanografía.
