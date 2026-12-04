# Sintaxis, tipos y control

Son dos ejemplos independientes. Tipos declara variables y calcula un total; Control contiene un método con for, if y acumulador, sin main propio.

Archivos de esta unidad: `Tipos.java`, `Control.java`.

## Bottom-up
Tipos.java: declarar variables → calcular → imprimir. Control.java: contrato sumarPares → total inicial → bucle → condición → retorno.

## Top-down
Empieza por el resultado esperado Cuaderno: 62.5; para Control, bosqueja sumarPares(10)=30 en un cliente temporal.

## Híbrido y comprobación
Ejecuta Tipos; luego prueba Control.sumarPares(10) y sumarPares(0) desde una clase temporal. No hay dependencia entre ambos archivos.

Trabaja en una copia. Usa las instrucciones de compilación de las cabeceras de las fuentes. Cuando no haya main, crea un cliente temporal fuera de la biblioteca. Los ejemplos independientes no requieren inventar dependencias ni separar los tipos internos en archivos adicionales.
