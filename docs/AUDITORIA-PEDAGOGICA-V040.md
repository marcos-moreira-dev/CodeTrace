# Auditoría pedagógica v0.4.0 — entrega 1

Se revisó el código de las 14 unidades de patrones generales Java 21 (56 fuentes), tomando como base el código fuente b65b9bc y el catálogo sin cambios de 4bcb2e0. Se mantienen los 244 archivos Java y los 1037 archivos de código totales. Se incorporan 14 guías locales y 3 diagramas por separado. Las guías cubren top-down, bottom-up e híbrido.

Hallazgos: la mayoría de las unidades ya son pequeñas; no se exige dividir record, Builder interno o lambda en más tipos. Se distingue fábrica simple de Factory Method. Se explicitan las limitaciones de Composite (sin ciclos indirectos), Command (deshacer LIFO), las tarifas double (no contabilidad real) y ReporteCsv (etiqueta fija ventas). No se cambia comportamiento sin una prueba específica. Próxima tanda: legibilidad de Command, Builder y otros ejemplos compactos; corrección del CSV general con prueba; estructuras de datos y algoritmos. Los demás lenguajes y los patrones Counter-Strike aún no están auditados semánticamente.

Las imágenes reales de las ocho aplicaciones JavaFX existen en el ZIP de feedback validado, pero todavía no están versionadas; no sustituirlas por diagramas. El motor y laboratorios pasaron las pruebas del commit 4bcb2e0 en Windows; esta nueva entrega necesita regresión.

## Revisión de legibilidad — Builder, Command y Template Method
Se reescribieron nueve fuentes de estas tres unidades para mostrar instrucciones y nombres de variables claramente. Se conservan las cabeceras, los tipos, las salidas de consola y el propósito. Template Method pasa el título a detalle, y prueba un segundo título; CSV admite títulos simples. La regresión de esta revisión todavía debe ejecutarse.

## Entrega 2 — estructuras de datos Java 21

22 unidades / 47 fuentes inventariadas y revisadas por roles; guías de construcción para todas, nueve diagramas selectivos. Se mejora la legibilidad de ColaEnlazada y ListaDobleCircular. GrafoPonderado valida el destino antes de mutar; el cliente prueba un destino inválido. GrafoGenerico aclara el coste de copiar vecinos y HashAbierto aclara que ambos ejemplos usan sondeo lineal. Se conserva el catálogo de 244 fuentes. La auditoría acumulada de las dos categorías abarca 103 fuentes, sin implicar que todas se hayan reescrito. La compilación y regresión del motor de esta entrega permanecen pendientes.

## Entrega 3 — algoritmos Java 21

34 fuentes / 19 carpetas: guías para todas y ocho diagramas selectivos. Se aclara el contrato del Dijkstra básico (validación global y centinela entero), el contraejemplo de cambio voraz y la legibilidad de burbuja e inserción binaria. En una copia del ZIP anterior con los cinco parches se compilaron las 34 fuentes con JDK 21, se ejecutaron 18 clientes y se comprobó Euclides e Insercion con un cliente temporal. Pendiente comprobar la identidad de los blobs publicados y ejecutar la regresión integral del motor. Catálogo original conservado. Cobertura acumulada de categorías: 137/244 fuentes Java. Los casos extremos de desbordamiento y grafos masivos siguen fuera del alcance de estas referencias didácticas.

## Entrega 4 — fundamentos Java 21

28 fuentes, 15 carpetas; guías para todas y cuatro diagramas selectivos (callback, cierre de recursos, tareas virtuales y streams). Los ejercicios independientes conservan sus tipos y archivos. Pedido rechaza totales no finitos y estado nulo, con pruebas en su cliente. El cliente de recursos comprueba fallo principal, fallo suprimido y que el proceso efectivamente falle. Se corrigen las explicaciones de Optional y comodines genéricos. Se compilaron 28 fuentes de una copia del ZIP con los cinco cambios (JDK 21), se ejecutaron 17 clientes y un cliente temporal verificó Control, Persona y Contrato. Pendiente comparar los blobs del commit y ejecutar regresión completa. Cobertura acumulada Java: 165/244 fuentes; 70 guías y 24 diagramas particulares. No se ha modificado el conteo del catálogo. Pendiente Counter-Strike (79 fuentes), y los restantes lenguajes.

## Entrega 5 — proyecto integrador Java 21

79 fuentes, 16 carpetas, 14 clientes. Se añaden guías por carpeta y tres diagramas (arquitectura MVC + Facade, construcción incremental y familias HUD). Se extrae prepararPartida del controlador, sin nuevas clases; EstadoPartida rechaza iniciar una ronda si la previa no tiene resultado. Se compilaron las 79 fuentes con JDK 21 a partir del ZIP anterior más los dos parches; se ejecutaron los 14 clientes y un cliente temporal verificó el rechazo de la transición inválida. Se compararon las salidas integradas de ambos builds bajo las mismas condiciones de captura: 52 líneas idénticas. Las guías explicitan límites (Composite sin ciclos indirectos, cadena acíclica, salida CSV ilustrativa). Cobertura de las cinco categorías Java: 244/244 fuentes, 86 guías y 27 diagramas particulares. Pendiente regresión completa de la integración y revisión de los otros 13 lenguajes. No se han publicado las capturas JavaFX todavía.

## Entrega 6 — TypeScript y alcance editorial definitivo

Java y TypeScript son los únicos lenguajes que reciben revisión pedagógica particular en v0.4.0. Los otros 12 conservan sus referencias, sin exigirles nuevas guías. JavaFX, PostgreSQL y Spring Boot continúan como colecciones especializadas.

TypeScript: 125 fuentes, 69 carpetas, guías para todas y cuatro diagramas. Se revisaron las responsabilidades de las unidades y se corrigieron Dijkstra básico (validación global de aristas y origen) y Template Method (título CSV recibido, con prueba). Compilación local de las 125 fuentes del ZIP original más los tres parches con tsc 5.8.3, ES2022, strict, commonjs y moduleDetection force; Node 22.16.0 ejecutó los 125 módulos originales sin error (67 con salida, 58 sin salida; no equivale a 125 pruebas funcionales). Se volvieron a ejecutar los dos clientes modificados después de aplicar los parches. No se verificó tsc 5.9.3 ni Node 24 en este entorno. Se mantiene catálogo de 1037 fuentes. Pendiente regresión del motor y comprobación visual. La auditoría particular cubre Java y TypeScript; no implica prueba exhaustiva de todos los casos extremos.

## Entrega 7 — PostgreSQL 18

Se incorporan nueve unidades adicionales al modelo integrado ya validado: tablas, restricciones, CRUD, consultas, JOIN, agregados, vistas, transacciones e índices. Todas usan los datos ficticios existentes; cada práctica con cambios se revierte. El ejecutor de Docker incluye nueve logs separados y conserva el aislamiento anterior. Se revisó la coherencia de consultas y resultados por inspección; no se dispone de PostgreSQL ni Docker en el entorno actual, así que las nueve unidades nuevas quedan pendientes de ejecución. No se amplía el catálogo original de 1037 fuentes; las unidades pertenecen a la colección de laboratorios.

## Entrega 8 — Spring Boot 4

Cinco nuevos proyectos independientes junto al catálogo ya validado: CRUD en memoria, selección de estrategia por DI, validación y errores, cliente HTTP local y monolito modular de dos dominios. Cada proyecto incluye POM Spring Boot 4.0.0, código Java 21, cliente de prueba HTTP con puerto aleatorio y guía de construcción. El script incorpora los cinco proyectos y sus informes. No se dispone de Maven ni dependencias Spring en el entorno actual; la compilación, ejecución y regresión de los proyectos nuevos están pendientes. Se mantiene el carácter didáctico: no son sistemas de producción, no hay persistencia ni ERP y no se agrega Spring al laboratorio SQL.

## Entrega 9 — integración y ergonomía de recursos

El catálogo de fuentes conserva 1037 entradas; la versión de caché pasa a v16 para no sobrescribir referencias v15 de sesiones antiguas. El diálogo muestra cantidades de fuentes y guías separadas. Las guías con nombres reservados BUILD_ORDER.md y documentos pedagógicos específicos se excluyen de la práctica y se visualizan como Markdown de consulta; README.md ordinario conserva su tratamiento anterior. Se unificó la extracción de recursos y se rechazan enlaces simbólicos dentro del paquete. La política SVG permite únicamente referencias de marcador a fragmentos internos, conservando el bloqueo de archivos externos, scripts y funciones activas. Se agregan pruebas unitarias e integradas; pendiente Maven completo y visualización real en WebView.

## Complemento de laboratorios

Siete diagramas selectivos adicionales: JOIN y SAVEPOINT en PostgreSQL; CRUD, DI, validación, cliente HTTP y módulos en Spring. El cliente HTTP incorpora límites de tres segundos de conexión/lectura y su prueba comprueba el caso 502. Los diagramas y pruebas aún requieren comprobación integral del artefacto final.

## Entrega 10 — capturas originales y QA de la candidata

Se publicaron los ocho PNG exactos de Windows: 116710 bytes, hashes de blobs comprobados contra el ZIP del usuario. Se añadió la galería y SHA256SUMS al catálogo. Se incorporaron pruebas de integridad de recursos y renderizado de imágenes del propio motor, verificación estática Python, workflow independiente para laboratorios y script de un solo ZIP de QA en Windows. El POM identifica una versión de desarrollo 0.4.0-SNAPSHOT; no se crea tag ni release. Verify y empaquetado Windows del commit 229f10b terminaron con éxito según GitHub Actions, pero las pruebas de la candidata final deben verificarse por separado.

## Protección de evidencia y QA

Cada guía JavaFX enlaza a su PNG original. La captura de diagnóstico genera exclusivamente un ZIP nuevo, sin sobrescribir la evidencia canónica. Se corrige la propagación de exit codes del ejecutor combinado y se añade una prueba Windows aislada que verifica una ejecución fallida, el informe exitoso restante y la exclusión de ZIP antiguos. Se bloquean también instrucciones XML de procesamiento externas a la raíz SVG. Pendiente verificar este último commit en CI.

## Entrega 11 — biblioteca centrada en el estudiante

El selector presenta 14 lenguajes más JavaFX 21, PostgreSQL 18 y Spring Boot 4 como colecciones separadas. Los 24 proyectos/unidades tienen rutas cortas; la proyección conserva fuentes, paquetes de dominio, capturas y diagramas. Los POM de JavaFX y Spring Boot permiten compilar proyectos de forma autónoma. BUILD_ORDER.md explica la intención de reconstruir software, no el orden de ejecución. Caché v17, sin borrar v15 ni v16.

Evidencia del commit 34bd03c29c1a003bd4d921ce0bf501b61e1b36f4: cuatro workflows completos aprobados, 17 trabajos exitosos. El trabajo flat-study-projects aprobó los ocho proyectos JavaFX compilados y los seis proyectos Spring Boot verificados desde las carpetas extraídas de la biblioteca. El primer intento Verify recibió HTTP 429 de Maven Central; su repetición aprobó. El portátil y el instalador se generaron. Se ajustan posteriormente instrucciones SQL independientes y protocolo de aceptación; esta modificación documental requiere su propia verificación antes de la publicación definitiva. No se cambia código de aplicación ni datos de referencia.

## Entrega 12 — comentarios técnicos de los laboratorios

Se anotaron los trece archivos SQL (incluidos los cuatro del modelo inicial), ocho aplicaciones JavaFX y su auxiliar de captura, y treinta fuentes y pruebas Spring Boot que utilizan el framework. No se agregan comentarios a los records y modelos de Java sin uso de las tecnologías. Los comentarios nuevos explican cláusulas, restricciones, APIs, anotaciones e integración, no resultados del negocio. Las sentencias SQL se compararon ignorando comentarios y espacios; conservan el texto ejecutable. Se preserva v17 mediante una nueva caché v18. Pendientes las pruebas completas del commit final y la aceptación visual de los comentarios.
