# Genéricos y PECS

List<? extends Number> permite leer Number; List<? super Integer> admite insertar Integer. El tipo concreto List<Number> satisface ambos contratos.

Archivos de esta unidad: `GenericosYContratos.java`.

## Bottom-up
Define sumar → agregarEnteros → main con List<Number>.

## Top-down
Bosqueja sumar una lista de números y agregar enteros; decide qué comodín satisface cada operación.

## Híbrido y comprobación
Agrega 2, 3, 5 y calcula 10.0. Prueba sumar List.of(1.5, 2.5) en una copia.

Trabaja en una copia. Usa las instrucciones de compilación de las cabeceras de las fuentes. Cuando no haya main, crea un cliente temporal fuera de la biblioteca. Los ejemplos independientes no requieren inventar dependencias ni separar los tipos internos en archivos adicionales.
