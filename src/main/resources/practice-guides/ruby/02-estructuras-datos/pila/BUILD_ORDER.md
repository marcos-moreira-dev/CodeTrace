# Pila LIFO — Ruby 3.3

## Concepto

Array con push y pop; se rechaza extracción vacía mediante IndexError. El cliente original verifica LIFO y cantidad, no el rechazo de pila vacía.

## Bottom-up

1. `pila.rb` — Pila, apilar, desapilar y cantidad.
2. `main.rb` — Apilar A,B,C, extraer C y B; comprobar cantidad 1.

## Top-down

1. `main.rb` — Bosquejar el uso del colaborador: Apilar A,B,C, extraer C y B; comprobar cantidad 1.
2. `pila.rb` — Definir e implementar los métodos necesarios: Pila, apilar, desapilar y cantidad.
3. `main.rb` — Completar require_relative y verificar el recorrido original.

## Híbrido

1. Reconstruir una operación mínima del modelo y probarla en una copia.
2. Completar los métodos requeridos por el cliente.
3. Ejecutar el cliente original.

## Comprobación

Desde una copia de esta carpeta, con Ruby 3.3:

```sh
ruby -c pila.rb
ruby -c main.rb
ruby main.rb
```

No requiere gemas externas. Los primeros comandos comprueban sintaxis; los bocetos top-down pueden no ejecutarse hasta completar colaboradores. require_relative resuelve la ruta respecto al archivo que carga el módulo.

Resultado esperado:

```text
Pila correcta
```

Esta guía se consulta, no se mecanografía.
