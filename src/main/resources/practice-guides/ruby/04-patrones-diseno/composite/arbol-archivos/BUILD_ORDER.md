# Composite — Ruby 3.3

## Concepto

Archivo y Carpeta exponen bytes por duck typing; la carpeta suma recursivamente. Solo se rechaza el ciclo directo, por lo que se presupone un árbol acíclico.

## Bottom-up

1. `elementos.rb` — Archivo, Carpeta, agregar y bytes.
2. `main.rb` — Construir proyecto/src con archivos de tamaños 120,80,20.

## Top-down

1. `main.rb` — Bosquejar el uso del colaborador: Construir proyecto/src con archivos de tamaños 120,80,20.
2. `elementos.rb` — Definir e implementar los métodos necesarios: Archivo, Carpeta, agregar y bytes.
3. `main.rb` — Completar require_relative y verificar el recorrido original.

## Híbrido

1. Reconstruir una operación mínima del modelo y probarla en una copia.
2. Completar los métodos requeridos por el cliente.
3. Ejecutar el cliente original.

## Comprobación

Desde una copia de esta carpeta, con Ruby 3.3:

```sh
ruby -c elementos.rb
ruby -c main.rb
ruby main.rb
```

No requiere gemas externas. Los primeros comandos comprueban sintaxis; los bocetos top-down pueden no ejecutarse hasta completar colaboradores. require_relative resuelve la ruta respecto al archivo que carga el módulo.

Resultado esperado:

```text
Bytes: 220
```

Esta guía se consulta, no se mecanografía.
