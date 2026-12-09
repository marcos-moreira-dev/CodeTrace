# Genéricos y contratos — Java 21

## Concepto

PECS: extends permite leer Number; super Integer permite insertar Integer. No se crean jerarquías adicionales.

## Bottom-up

1. `GenericosYContratos.java`: definir sumar con List<? extends Number>.
2. Definir agregarEnteros con List<? super Integer>.
3. Crear List<Number>, agregar valores y mostrar total.

## Top-down

1. Bosquejar agregar y sumar 2,3,5.
2. En `GenericosYContratos.java`, deducir los comodines requeridos y completar ambas operaciones.

Los bocetos pueden no compilar hasta completar sus colaboradores. No se crean archivos adicionales para separar tipos internos.

## Híbrido y comprobación

Reconstruye primero un caso mínimo, completa la unidad y comprueba el ejemplo. En PowerShell, desde una copia de esta carpeta, con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out GenericosYContratos.java
java -cp out GenericosYContratos
```

Si falla javac, no ejecutes los clientes.

Resultado esperado:

```text
Total: 10.0
```

## Reto

Probar sumar una List<Double> y explicar por qué no se agregan enteros a la fuente extends.

Esta guía se consulta, no se mecanografía.
