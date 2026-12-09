# Cola enlazada — Ruby 3.3

## Concepto

Nodos dinámicos Struct; primero y ultimo permiten operar en tiempo constante. Ambos vuelven a nil al vaciar.

## Bottom-up

1. `cola.rb` — ColaEnlazada, Nodo, cantidad, encolar y desencolar.
2. `main.rb` — Insertar A,B, vaciar y reutilizar con C.

## Top-down

1. `main.rb` — Bosquejar el uso del colaborador: Insertar A,B, vaciar y reutilizar con C.
2. `cola.rb` — Definir e implementar los métodos necesarios: ColaEnlazada, Nodo, cantidad, encolar y desencolar.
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
Cola enlazada correcta
```

Esta guía se consulta, no se mecanografía.
