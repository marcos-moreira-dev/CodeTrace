# Concurrencia con hilos virtuales

ExecutorService recibe dos tareas y devuelve Future. get espera el resultado y puede propagar fallos; try-with-resources cierra el ejecutor. No mide rendimiento.

Archivos de esta unidad: `ConcurrenciaVirtual.java`.

## Bottom-up
Crear ejecutor → enviar tarea entera → enviar tarea de texto → get → cierre automático.

## Top-down
Bosqueja qué tareas quieres ejecutar y qué tipos de resultado necesitas; después define las lambdas.

## Híbrido y comprobación
Predice 42 y tarea finalizada. La impresión tiene orden fijo por los get, no implica que las tareas terminaron en ese orden.

Trabaja en una copia. Usa las instrucciones de compilación de las cabeceras de las fuentes. Cuando no haya main, crea un cliente temporal fuera de la biblioteca. Los ejemplos independientes no requieren inventar dependencias ni separar los tipos internos en archivos adicionales.

## Diagrama explicativo

![Flujo del ejemplo](tareas.svg)
