# Factory Method — Ruby 3.3

## Concepto

Creador fija preparar y delega crear en una subclase. El método base privado expresa un requisito mediante NotImplementedError.

## Bottom-up

1. `fabrica.rb` — ExportadorTexto, Creador y CreadorTexto.
2. `main.rb` — Preparar Factura 001.

## Top-down

1. `main.rb` — Bosquejar el uso del colaborador: Preparar Factura 001.
2. `fabrica.rb` — Definir e implementar los métodos necesarios: ExportadorTexto, Creador y CreadorTexto.
3. `main.rb` — Completar require_relative y verificar el recorrido original.

## Híbrido

1. Reconstruir una operación mínima del modelo y probarla en una copia.
2. Completar los métodos requeridos por el cliente.
3. Ejecutar el cliente original.

## Comprobación

Desde una copia de esta carpeta, con Ruby 3.3:

```sh
ruby -c fabrica.rb
ruby -c main.rb
ruby main.rb
```

No requiere gemas externas. Los primeros comandos comprueban sintaxis; los bocetos top-down pueden no ejecutarse hasta completar colaboradores. require_relative resuelve la ruta respecto al archivo que carga el módulo.

Resultado esperado:

```text
TXT: Factura 001
```

Esta guía se consulta, no se mecanografía.
