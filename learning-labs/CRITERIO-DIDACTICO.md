# Criterio editorial: programar sin IA

Un arquetipo es un tipo de producto reconocible, no una colección infinita de funcionalidades.
Los ejercicios deben ser reconstruibles a mano: nombres claros, una responsabilidad por archivo cuando sea útil, flujo visible, ejemplos pequeños y ejecutables. Preferir bucles y condiciones legibles, evitar cadenas innecesarias y abstracciones sin propósito. Usar comentarios para explicar decisiones, no para repetir cada instrucción. No obligar a separar tipos privados triviales. Evitar convertir ejemplos en proyectos de producción: no imponer ORM, interfaces, DTO, factories o frameworks si no enseñan el concepto. Un objetivo de 20–100 líneas por clase sirve como señal orientativa, no como regla rígida; la claridad manda. Separar código de aprendizaje de herramientas de prueba.

## Auditoría de complejidad
El inventario AUDITORIA-ORDEN.md clasifica rutas, no complejidad semántica. Antes de simplificar cada unidad existente: leer código, identificar el concepto, conservar pruebas/salidas, eliminar ruido, contrastar con convenciones del lenguaje. No reescribir automáticamente 1037 referencias. Para cada unidad con dependencias reales entre archivos, documentar recorridos razonables de construcción; para una sola fuente, explicar los pasos dentro de ella cuando aporten valor. No inventar dependencias entre ejemplos autónomos. Mantener código de referencia y soluciones ejecutables.

## Diagramas selectivos
Incluir un diagrama solo si reduce la dificultad de entender una estructura, colaboración, flujo, transformación, estado o interfaz. UML es opcional; preferir la representación más clara. Usar SVG locales con nombres de clases y datos reales del ejercicio, indicar si es esquema conceptual y no presentarlo como captura. Las capturas auténticas ilustran el resultado visual, no sustituyen los diagramas explicativos. Evitar duplicar código trivial o adornar cada unidad. Revisar que las referencias relativas funcionen offline. Para la auditoría futura: priorizar punteros, estructuras enlazadas, árboles, grafos, recursión, algoritmos por etapas, patrones y casos de integración. No declarar diagramas revisados si el código correspondiente no se ha leído.

## Alcance histórico v0.4.0
Guías particulares de construcción y diagramas selectivos para Java 21 y TypeScript; los otros doce lenguajes permanecen como material de consulta y práctica. Las colecciones de JavaFX, PostgreSQL y Spring Boot mantienen su alcance especializado.

## Comentarios junto a la tecnología

Los ejemplos SQL, JavaFX y Spring Boot explican en español los mecanismos propios de la tecnología junto a la cláusula, API o anotación correspondiente. No se comenta cada línea de Java ni se anticipan resultados de negocio en el código SQL. Los resultados, el itinerario y el dominio se explican en las guías. Las consultas SQL se distribuyen por cláusulas para evitar líneas monolíticas; los comentarios largos se colocan inmediatamente encima de la expresión cuando sea más legible. Las clases de datos o lógica Java que no usan el framework no necesitan comentarios artificiales. La cache v18 conserva las referencias anteriores.

## Alineación documental transversal

La política se aplica a todos los lenguajes y colecciones, de manera proporcional. Distinguir:

- Ejercicio elemental: basta el código y una explicación breve cuando sea útil.
- Unidad estructurada: BUILD_ORDER.md con concepto, colaboradores, rutas reales, órdenes y comprobación.
- Arquetipo de software: DOMINIO.md explica propósito, vocabulario, reglas, representación computacional y alcance real; BUILD_ORDER.md describe la reconstrucción. DISENO.md y resultados visuales solo cuando aporten valor.
- Sistema integral: dominio compartido, casos de uso, reglas, arquitectura, guías por módulo y evidencia de pruebas. Distinguir diseño objetivo, implementación y validación.

No imponer archivos adicionales a ejemplos independientes. Una carpeta física no equivale a una unidad semántica. El orden de lectura, diseño, escritura, compilación, ejecución y comprobación no es el mismo.

### Construcción y legibilidad

En unidades con colaboradores, separar Bottom-up y Top-down mediante listas numeradas con nombres y rutas reales y una frase sobre la responsabilidad de cada paso. Top-down admite bocetos inicialmente incompletos; no confundir con una compilación válida. Cuando convenga, añadir una ruta híbrida por incrementos verificables. Un archivo puede aparecer varias veces sin dividir artificialmente sus tipos internos.

Distinguir código a practicar, configuración, recursos, auxiliares y pruebas. Indicar directorio, requisitos, comandos y resultados esperados. Usar párrafos breves, encabezados y listas; no comprimir itinerarios en un párrafo de flechas. En CodeTrace, localizar los documentos por el árbol de referencia; no depender de enlaces interactivos.

### Validación semántica

Contrastar nombres, contratos, estados, relaciones, restricciones, resultados y valores de ejemplo con la implementación. En cada SVG distinguir invocación, respuesta, dependencia, realización, composición, orden o transición. Cuando el esquema sea conceptual, identificarlo como tal y explicar las simplificaciones. No confundir interfaz con instancia ejecutable. Los diagramas de estados deben expresar transiciones reales y sus condiciones; los ERD deben indicar claves y cardinalidades pertinentes. Los gráficos de algoritmos deben conservar invariantes y cálculos correctos.

### Integridad y alcance de la intervención

Mantener los 1037 archivos de referencia generales y sus bytes; no modificar código funcional ni dependencias para justificar un documento. Registrar defectos funcionales por separado. Incluir los Markdown y SVG suplementarios en sus catálogos, sin contarlos como código de práctica. Preservar cachés y sesiones previas. Validar rutas en la biblioteca materializada, renderizado offline, elegibilidad de práctica y pruebas de regresión. No afirmar una ejecución o inspección visual que todavía no se realizó.
