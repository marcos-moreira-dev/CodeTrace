# Cómo construir software
No confundir orden de diseño, escritura, compilación, ejecución, lectura y pruebas.
## Top-down
Esboza el contrato o cliente que deseas utilizar, identifica colaboradores, define interfaces necesarias y completa sus implementaciones. El primer boceto no tiene por qué compilar.
![Top-down](diagramas/top-down.svg)
## Bottom-up
Construye tipos de dominio y operaciones pequeñas comprobables, después servicios y cliente. No inventes abstracciones antes de conocer su uso.
![Bottom-up](diagramas/bottom-up.svg)
## Incremental híbrido
Construye una funcionalidad pequeña de extremo a extremo, prueba, refactoriza y repite. Un esqueleto visual puede usar datos ficticios antes de persistir.
![Incremental](diagramas/incremental.svg)
## Capas y MVC
Presentación, lógica y datos son responsabilidades lógicas. MVC separa modelo, vista y coordinación de interacción; puede convivir con capas. No confundir capa con nivel físico de despliegue.
![Capas](diagramas/capas.svg)
## Práctica
Antes de mecanografiar, escribe en papel qué debe hacer la unidad, predice sus dependencias y elige un recorrido. Al terminar, modifica una regla en una copia y comprueba su resultado. En las unidades de un solo archivo, empieza por un caso de uso y extrae funciones solo cuando tenga sentido. Un orden alternativo es válido si conserva contratos e invariantes.
