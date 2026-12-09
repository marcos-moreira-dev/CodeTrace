# Hash abierto — Ruby 3.3

## Concepto

Sondeo lineal con clave.hash módulo capacidad. Una actualización no aumenta cantidad. No hay borrado ni resize; los hashes de cadenas pueden variar entre procesos, por lo que A y B no garantizan una colisión.

## Bottom-up

1. `tabla.rb` — HashAbierto, poner y buscar.
2. `main.rb` — Insertar A,B, actualizar A, comprobar ausencia de X y rechazar C por saturación.

## Top-down

1. `main.rb` — Bosquejar el uso del colaborador: Insertar A,B, actualizar A, comprobar ausencia de X y rechazar C por saturación.
2. `tabla.rb` — Definir e implementar los métodos necesarios: HashAbierto, poner y buscar.
3. `main.rb` — Completar require_relative y verificar el recorrido original.

## Híbrido

1. Reconstruir una operación mínima del modelo y probarla en una copia.
2. Completar los métodos requeridos por el cliente.
3. Ejecutar el cliente original.

## Comprobación

Desde una copia de esta carpeta, con Ruby 3.3:

```sh
ruby -c tabla.rb
ruby -c main.rb
ruby main.rb
```

No requiere gemas externas. Los primeros comandos comprueban sintaxis; los bocetos top-down pueden no ejecutarse hasta completar colaboradores. require_relative resuelve la ruta respecto al archivo que carga el módulo.

Resultado esperado:

```text
Tabla llena controlada
```

Esta guía se consulta, no se mecanografía.
