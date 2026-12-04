# Recursos y excepciones suprimidas

El recurso simula fallos en procesar y close. El cuerpo produce la excepción principal; el cierre fallido se conserva en getSuppressed.

Archivos de esta unidad: `RecursoDemostrativo.java`, `MainRecursosYSuppressed.java`.

## Bottom-up
RecursoDemostrativo.java → constructor → procesar → close → MainRecursosYSuppressed.java.

## Top-down
Bosqueja el try-with-resources y qué errores esperas → define RecursoDemostrativo.java → completa el cliente.

## Híbrido y comprobación
Comprueba principal Error del proceso demostración y una suprimida Error al cerrar demostración. No hay archivos ni conexiones reales.

Trabaja en una copia. Usa las instrucciones de compilación de las cabeceras de las fuentes. Cuando no haya main, crea un cliente temporal fuera de la biblioteca. Los ejemplos independientes no requieren inventar dependencias ni separar los tipos internos en archivos adicionales.

## Diagrama explicativo

![Flujo del ejemplo](cierre.svg)
