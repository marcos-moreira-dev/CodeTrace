# Heap máximo — Ruby 3.3

## Concepto

Padre mayor o igual que hijos. El arreglo no queda completamente ordenado; extraer restaura el heap.

## Bottom-up

1. `heap.rb` — HeapMaximo, insertar con ascenso y extraer con descenso.
2. `main.rb` — Insertar 4,1,9,7,2 y extraer 9,7,4,2,1.

## Top-down

1. `main.rb` — Bosquejar el uso del colaborador: Insertar 4,1,9,7,2 y extraer 9,7,4,2,1.
2. `heap.rb` — Definir e implementar los métodos necesarios: HeapMaximo, insertar con ascenso y extraer con descenso.
3. `main.rb` — Completar require_relative y verificar el recorrido original.

## Híbrido

1. Reconstruir una operación mínima del modelo y probarla en una copia.
2. Completar los métodos requeridos por el cliente.
3. Ejecutar el cliente original.

## Comprobación

Desde una copia de esta carpeta, con Ruby 3.3:

```sh
ruby -c heap.rb
ruby -c main.rb
ruby main.rb
```

No requiere gemas externas. Los primeros comandos comprueban sintaxis; los bocetos top-down pueden no ejecutarse hasta completar colaboradores. require_relative resuelve la ruta respecto al archivo que carga el módulo.

Resultado esperado:

```text
Max heap correcto
```

Esta guía se consulta, no se mecanografía.
