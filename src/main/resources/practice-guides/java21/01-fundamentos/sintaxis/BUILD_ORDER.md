# Sintaxis y control — Java 21

## Concepto

Tipos.java es un cliente autónomo; Control.java solo declara sumarPares. No existe dependencia entre ambos.

## Bottom-up

1. `Tipos.java`: declarar valores, calcular total e imprimir.
2. `Control.java`: definir sumarPares, acumulador, bucle, condición y retorno.

## Top-down

1. `Tipos.java`: partir de Cuaderno: 62.5 y true; completar datos.
2. `Control.java`: partir del resultado sumarPares(10)=30; deducir algoritmo y firma.

Los bocetos pueden no compilar hasta completar sus colaboradores. No se crean archivos adicionales para separar tipos internos.

## Híbrido y comprobación

Reconstruye primero un caso mínimo, completa la unidad y comprueba el ejemplo. En PowerShell, desde una copia de esta carpeta, con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out Tipos.java Control.java
java -cp out Tipos
```

Si falla javac, no ejecutes los clientes.

Resultado esperado:

```text
Cuaderno: 62.5
true
Control.java: sin main; un cliente temporal para sumarPares(10) obtiene 30.
```

## Reto

Probar sumarPares(0) en un cliente temporal.

Esta guía se consulta, no se mecanografía.
