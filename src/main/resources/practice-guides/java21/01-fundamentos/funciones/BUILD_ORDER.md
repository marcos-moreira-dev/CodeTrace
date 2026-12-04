# Métodos, lambdas y callbacks

Excepciones y Lambdas son independientes; Receptor es el contrato que necesita Callbacks. ReferenciasYCallbacks usa IntUnaryOperator y Runnable sin depender de Receptor.

Archivos de esta unidad: `Excepciones.java`, `Lambdas.java`, `Receptor.java`, `Callbacks.java`, `ReferenciasYCallbacks.java`.

## Bottom-up
Primero Excepciones.java y Lambdas.java por separado. Después Receptor.java → Callbacks.java. Termina con ReferenciasYCallbacks.java.

## Top-down
Bosqueja notificar(texto, receptor) en Callbacks.java → define Receptor.java → completa Callbacks. Los otros tres ejemplos pueden escribirse en cualquier orden.

## Híbrido y comprobación
Ejecuta primero la lambda que duplica 7. Luego pasa mostrar como referencia sin invocarlo hasta recibir. Contrasta con Runnable.run() y con el rechazo del divisor cero.

Trabaja en una copia. Usa las instrucciones de compilación de las cabeceras de las fuentes. Cuando no haya main, crea un cliente temporal fuera de la biblioteca. Los ejemplos independientes no requieren inventar dependencias ni separar los tipos internos en archivos adicionales.

## Diagrama explicativo

![Flujo del ejemplo](callback.svg)
