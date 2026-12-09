# Optional y resultados — Java 21

## Concepto

Optional expresa ausencia en el retorno; map transforma el valor presente y orElseGet calcula alternativa si falta. No sustituye todos los campos ni referencias.

## Bottom-up

1. `OptionalYResultados.java`: definir encontrar con ofNullable.
2. Preparar mapa de nombres; transformar el resultado presente.
3. Consultar id ausente y proporcionar alternativa.

## Top-down

1. Bosquejar las salidas ADA y NO EXISTE.
2. En `OptionalYResultados.java`, definir encontrar y completar transformaciones.

Los bocetos pueden no compilar hasta completar sus colaboradores. No se crean archivos adicionales para separar tipos internos.

## Híbrido y comprobación

Reconstruye primero un caso mínimo, completa la unidad y comprueba el ejemplo. En PowerShell, desde una copia de esta carpeta, con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out OptionalYResultados.java
java -cp out OptionalYResultados
```

Si falla javac, no ejecutes los clientes.

Resultado esperado:

```text
ADA
NO EXISTE
```

## Reto

Usar un id ausente con orElseGet y observar cuándo se invoca el proveedor.

Esta guía se consulta, no se mecanografía.
