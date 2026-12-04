# Optional y ausencia

Optional.ofNullable hace explícita la ausencia. map transforma un valor presente; orElseGet calcula una alternativa cuando falta. Java no obliga a usar el resultado.

Archivos de esta unidad: `OptionalYResultados.java`.

## Bottom-up
Mapa → encontrar → caso presente con map → caso ausente → imprimir.

## Top-down
Bosqueja búsqueda por ID y sus dos resultados, después define encontrar.

## Híbrido y comprobación
42 devuelve ADA y 99 devuelve NO EXISTE. No confundas Optional con una obligación de capturar una excepción.

Trabaja en una copia. Usa las instrucciones de compilación de las cabeceras de las fuentes. Cuando no haya main, crea un cliente temporal fuera de la biblioteca. Los ejemplos independientes no requieren inventar dependencias ni separar los tipos internos en archivos adicionales.
