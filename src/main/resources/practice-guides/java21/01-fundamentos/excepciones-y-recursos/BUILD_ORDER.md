# Excepciones y recursos

leerNumero abre un BufferedReader sobre StringReader. IOException es checked; NumberFormatException es unchecked. El recurso se cierra al salir del try.

Archivos de esta unidad: `ExcepcionesYRecursos.java`.

## Bottom-up
Define leerNumero → abre recurso → convierte a int → main y catch.

## Top-down
Bosqueja leerNumero("25") y un fallo de conversión; escribe el contrato y el manejo.

## Híbrido y comprobación
Cambia el texto a abc en una copia para ver el catch. No abre archivos reales.

Trabaja en una copia. Usa las instrucciones de compilación de las cabeceras de las fuentes. Cuando no haya main, crea un cliente temporal fuera de la biblioteca. Los ejemplos independientes no requieren inventar dependencias ni separar los tipos internos en archivos adicionales.
