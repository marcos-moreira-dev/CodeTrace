# Tipos propios y contratos

Persona es un record con validación de edad y consulta esMayorDeEdad. Contrato es una interfaz funcional con método abstracto y uno default. No dependen entre sí ni tienen main.

Archivos de esta unidad: `Persona.java`, `Contrato.java`.

## Bottom-up
Persona.java: componentes → constructor compacto → consulta. Contrato.java: calcular → aplica.

## Top-down
Bosqueja una Persona de 18 años y un Contrato que aplique un descuento del 10 %. Después escribe cada tipo por separado.

## Híbrido y comprobación
En un cliente temporal, prueba edades 17 y 18, y una lambda subtotal -> subtotal * 0.9; comprueba aplica(0).

Trabaja en una copia. Usa las instrucciones de compilación de las cabeceras de las fuentes. Cuando no haya main, crea un cliente temporal fuera de la biblioteca. Los ejemplos independientes no requieren inventar dependencias ni separar los tipos internos en archivos adicionales.
