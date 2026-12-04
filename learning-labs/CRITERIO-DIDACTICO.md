# Criterio editorial: programar sin IA

Un arquetipo es un tipo de producto reconocible, no una colección infinita de funcionalidades.
Los ejercicios deben ser reconstruibles a mano: nombres claros, una responsabilidad por archivo cuando sea útil, flujo visible, ejemplos pequeños y ejecutables. Preferir bucles y condiciones legibles, evitar cadenas innecesarias y abstracciones sin propósito. Usar comentarios para explicar decisiones, no para repetir cada instrucción. No obligar a separar tipos privados triviales. Evitar convertir ejemplos en proyectos de producción: no imponer ORM, interfaces, DTO, factories o frameworks si no enseñan el concepto. Un objetivo de 20–100 líneas por clase sirve como señal orientativa, no como regla rígida; la claridad manda. Separar código de aprendizaje de herramientas de prueba.

## Auditoría de complejidad
El inventario AUDITORIA-ORDEN.md clasifica rutas, no complejidad semántica. Antes de simplificar cada unidad existente: leer código, identificar el concepto, conservar pruebas/salidas, eliminar ruido, contrastar con convenciones del lenguaje. No reescribir automáticamente 1037 referencias. Para cada unidad multiarchivo documentar recorridos razonables de construcción; para una sola fuente, explicar los pasos dentro de ella. Mantener código de referencia y soluciones ejecutables.

## Diagramas selectivos
Incluir un diagrama solo si reduce la dificultad de entender una estructura, colaboración, flujo, transformación, estado o interfaz. UML es opcional; preferir la representación más clara. Usar SVG locales con nombres de clases y datos reales del ejercicio, indicar si es esquema conceptual y no presentarlo como captura. Las capturas auténticas ilustran el resultado visual, no sustituyen los diagramas explicativos. Evitar duplicar código trivial o adornar cada unidad. Revisar que las referencias relativas funcionen offline. Para la auditoría futura: priorizar punteros, estructuras enlazadas, árboles, grafos, recursión, algoritmos por etapas, patrones y casos de integración. No declarar diagramas revisados si el código correspondiente no se ha leído.

## Alcance v0.4.0
Guías particulares de construcción y diagramas selectivos para Java 21 y TypeScript; los otros doce lenguajes permanecen como material de consulta y práctica. Las colecciones de JavaFX, PostgreSQL y Spring Boot mantienen su alcance especializado.

## Comentarios junto a la tecnología

Los ejemplos SQL, JavaFX y Spring Boot explican en español los mecanismos propios de la tecnología junto a la cláusula, API o anotación correspondiente. No se comenta cada línea de Java ni se anticipan resultados de negocio en el código SQL. Los resultados, el itinerario y el dominio se explican en las guías. Las consultas SQL se distribuyen por cláusulas para evitar líneas monolíticas; los comentarios largos se colocan inmediatamente encima de la expresión cuando sea más legible. Las clases de datos o lógica Java que no usan el framework no necesitan comentarios artificiales. La cache v18 conserva las referencias anteriores.
