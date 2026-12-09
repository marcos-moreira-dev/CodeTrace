# Abstract Factory — Ruby 3.3

## Concepto

Cada fábrica produce botón y diálogo del mismo tema, mediante duck typing. Son representaciones textuales y no controles gráficos.

## Bottom-up

1. `familias.rb` — Texto, FabricaClara y FabricaOscura.
2. `main.rb` — Invocar pantalla con ambos temas.

## Top-down

1. `main.rb` — Bosquejar el uso del colaborador: Invocar pantalla con ambos temas.
2. `familias.rb` — Definir e implementar los métodos necesarios: Texto, FabricaClara y FabricaOscura.
3. `main.rb` — Completar require_relative y verificar el recorrido original.

## Híbrido

1. Reconstruir una operación mínima del modelo y probarla en una copia.
2. Completar los métodos requeridos por el cliente.
3. Ejecutar el cliente original.

## Comprobación

Desde una copia de esta carpeta, con Ruby 3.3:

```sh
ruby -c familias.rb
ruby -c main.rb
ruby main.rb
```

No requiere gemas externas. Los primeros comandos comprueban sintaxis; los bocetos top-down pueden no ejecutarse hasta completar colaboradores. require_relative resuelve la ruta respecto al archivo que carga el módulo.

Resultado esperado:

```text
[ OK ] / Ventana clara
< OK > / Ventana oscura
```

Esta guía se consulta, no se mecanografía.
