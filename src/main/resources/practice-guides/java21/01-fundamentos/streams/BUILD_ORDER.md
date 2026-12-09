# Streams y filtros — Java 21

## Concepto

filter conserva los productos que cumplen el predicado; map obtiene nombres; toList materializa el resultado. La fuente no cambia; la evaluación de operaciones intermedias es diferida.

## Bottom-up

1. `StreamsYFiltros.java`: definir record Producto y lista.
2. Construir stream, filtrar precio menor que 10 y mapear nombres.
3. Materializar e imprimir resultado y tamaño original.

## Top-down

1. Bosquejar Sensor y Cable como resultados.
2. En `StreamsYFiltros.java`, deducir predicado, transformación y operación terminal.

Los bocetos pueden no compilar hasta completar sus colaboradores. No se crean archivos adicionales para separar tipos internos.

## Híbrido y comprobación

Reconstruye primero un caso mínimo, completa la unidad y comprueba el ejemplo. En PowerShell, desde una copia de esta carpeta, con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out StreamsYFiltros.java
java -cp out StreamsYFiltros
```

Si falla javac, no ejecutes los clientes.

Resultado esperado:

```text
Productos económicos: [Sensor, Cable]
Fuente original: 3
```

## Reto

Cambiar el umbral y comparar resultado con fuente.

Esta guía se consulta, no se mecanografía.

## Diagrama explicativo

![Flujo del ejemplo](pipeline.svg)
