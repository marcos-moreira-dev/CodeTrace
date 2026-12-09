# Builder — Ruby 3.3

## Concepto

Data.define ofrece un registro con atributos de solo lectura; el builder copia y congela el arreglo de cabeceras. No garantiza inmutabilidad profunda de las cadenas ni realiza HTTP.

## Bottom-up

1. `solicitud.rb` — Solicitud, SolicitudBuilder, métodos fluidos y construir.
2. `main.rb` — Construir POST /facturas con una cabecera.

## Top-down

1. `main.rb` — Bosquejar el uso del colaborador: Construir POST /facturas con una cabecera.
2. `solicitud.rb` — Definir e implementar los métodos necesarios: Solicitud, SolicitudBuilder, métodos fluidos y construir.
3. `main.rb` — Completar require_relative y verificar el recorrido original.

## Híbrido

1. Reconstruir una operación mínima del modelo y probarla en una copia.
2. Completar los métodos requeridos por el cliente.
3. Ejecutar el cliente original.

## Comprobación

Desde una copia de esta carpeta, con Ruby 3.3:

```sh
ruby -c solicitud.rb
ruby -c main.rb
ruby main.rb
```

No requiere gemas externas. Los primeros comandos comprueban sintaxis; los bocetos top-down pueden no ejecutarse hasta completar colaboradores. require_relative resuelve la ruta respecto al archivo que carga el módulo.

Resultado esperado:

```text
POST /facturas (1 cabecera)
```

Esta guía se consulta, no se mecanografía.
