# Excepciones y recursos — Java 21

## Concepto

leerNumero usa BufferedReader sobre StringReader. IOException es checked; NumberFormatException es unchecked. El recurso se cierra al salir de try. No hay archivos reales.

## Bottom-up

1. `ExcepcionesYRecursos.java`: definir leerNumero y su contrato throws.
2. Validar texto, abrir recurso y convertir la línea.
3. Definir main con try y catch múltiple.

## Top-down

1. Bosquejar leerNumero("25") y el caso de conversión fallida.
2. Deducir el contrato y completar leerNumero y main en `ExcepcionesYRecursos.java`.

Los bocetos pueden no compilar hasta completar sus colaboradores. No se crean archivos adicionales para separar tipos internos.

## Híbrido y comprobación

Reconstruye primero un caso mínimo, completa la unidad y comprueba el ejemplo. En PowerShell, desde una copia de esta carpeta, con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out ExcepcionesYRecursos.java
java -cp out ExcepcionesYRecursos
```

Si falla javac, no ejecutes los clientes.

Resultado esperado:

```text
Número: 25
```

## Reto

Cambiar el argumento a abc en una copia y observar el catch.

Esta guía se consulta, no se mecanografía.
