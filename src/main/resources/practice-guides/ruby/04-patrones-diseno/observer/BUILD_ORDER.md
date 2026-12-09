# Centro de eventos elemental — Ruby 3.3

## Concepto

Almacena bloques y los llama síncronamente; no tiene desuscripción, validación del bloque ni instantánea de suscriptores.

## Bottom-up

1. `centro_eventos.rb` — CentroEventos, registrar y publicar.
2. `main.rb` — Registrar un bloque y publicar Factura 001.

## Top-down

1. `main.rb` — Bosquejar el uso del colaborador: Registrar un bloque y publicar Factura 001.
2. `centro_eventos.rb` — Definir e implementar los métodos necesarios: CentroEventos, registrar y publicar.
3. `main.rb` — Completar require_relative y verificar el recorrido original.

## Híbrido

1. Reconstruir una operación mínima del modelo y probarla en una copia.
2. Completar los métodos requeridos por el cliente.
3. Ejecutar el cliente original.

## Comprobación

Desde una copia de esta carpeta, con Ruby 3.3:

```sh
ruby -c centro_eventos.rb
ruby -c main.rb
ruby main.rb
```

No requiere gemas externas. Los primeros comandos comprueban sintaxis; los bocetos top-down pueden no ejecutarse hasta completar colaboradores. require_relative resuelve la ruta respecto al archivo que carga el módulo.

Resultado esperado:

```text
Evento: Factura 001
```

Esta guía se consulta, no se mecanografía.
