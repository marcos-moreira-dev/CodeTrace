# Cierre curricular — candidato de lanzamiento

Alcance congelado. No se agregan ejercicios por volumen ni se reescribe Java. El catálogo v40 conserva las 2.122 referencias previas, incorpora los 789 archivos de las 498 unidades V11 (incluidos sus proyectos) y añade 292 recursos del libro TypeScript (266 fragmentos, 23 bloques auxiliares y tres documentos de apoyo). Total: 3.203 archivos, no 3.203 programas.

- Java 21: conservar la biblioteca anterior, su especificación oficial y los verificadores JLS e integral.
- TypeScript: conservar íntegramente los fragmentos de la edición libre de The Concise TypeScript Book, con atribución CC BY 4.0 fuera del código. Los diagnósticos intencionales y los fragmentos dependientes de contexto no son necesariamente ejecutables.
- C# y Python V11: ejemplos originales y adaptaciones de objetivos pedagógicos de Nakov y Downey, respectivamente; no constituyen una reproducción exhaustiva de los libros.
- C y C++: ejemplos adicionales originales y proyectos con fuentes/cabeceras explícitas.

Las referencias originales y las nuevas unidades se comprueban por vías separadas. scripts/validar-recursos-cierre.py verifica inventario y huellas; scripts/verificar-cierre.py ejecuta las 498 unidades aisladas y conserva un informe incremental. Las pruebas previas de Java, de la biblioteca anterior, de la aplicación y del empaquetado siguen vigentes. No fusionar ni publicar un instalador oficial hasta validar la revisión final.
