# Reconstrucción Spring Boot — del cálculo al sistema completo

## Preparación de la versión distribuida

Copia pom.xml, src/main/resources/application.properties y src/main/resources/sri/factura-demo.xsd; conserva los paquetes de Java. Prepara una base nueva siguiendo los siete SQL de 01-postgresql y configura las credenciales demo conforme a EJECUCION.md. Los caminos de las clases de las dos rutas siguientes son relativos a src/main/java/com/mmdev/facturador. No son comandos ni obligan a compilar después de escribir cada archivo. Los tipos internos siguen en su fuente original.

## Bottom-up — reconstrucción actual

Empieza por los datos, el cálculo y la persistencia; incorpora los servicios y después las entradas HTTP. Estas fases son una ruta didáctica, no un orden de inicialización de Spring.

### Cálculo puro

1. `dominio/Linea.java`
2. `dominio/ResultadoLinea.java`
3. `dominio/Totales.java`
4. `dominio/CalculadoraFactura.java`

### Catálogos y comprador

1. `catalogo/Producto.java`
2. `catalogo/Tarifa.java`
3. `catalogo/CatalogoRepository.java`
4. `clientes/Cliente.java`
5. `clientes/ClienteRepository.java`
6. `catalogo/AdministracionCatalogos.java`
7. `catalogo/AdministracionCatalogosController.java`

### Contratos y persistencia del borrador

1. `facturacion/VistaPreviaSolicitud.java`
2. `facturacion/VistaPrevia.java`
3. `facturacion/LineaResuelta.java`
4. `facturacion/VistaPreviaService.java`
5. `facturacion/FacturacionController.java`
6. `facturacion/BorradorSolicitud.java`
7. `facturacion/Borrador.java`
8. `facturacion/BorradorRepository.java`
9. `facturacion/BorradorService.java`
10. `facturacion/BorradorController.java`

### Emisión e historial

1. `facturacion/EmisionSolicitud.java`
2. `facturacion/FacturaEmitida.java`
3. `facturacion/EmisionRepository.java`
4. `facturacion/EmisionService.java`
5. `facturacion/EmisionController.java`
6. `facturacion/HistorialService.java`
7. `facturacion/HistorialController.java`

### Acceso

1. `seguridad/SeguridadConfig.java`
2. `seguridad/UsuariosDemo.java`
3. `seguridad/SesionController.java`

### Simulación local, cobros y corrección

1. `sri/XmlDemo.java`
2. `sri/SimuladorSri.java`
3. `sri/DocumentosDemo.java`
4. `sri/SimuladorController.java`
5. `cobros/CobrosService.java`
6. `cobros/CobrosController.java`
7. `facturacion/MonitorController.java`
8. `facturacion/CorreccionService.java`
9. `facturacion/CorreccionController.java`

### Representación y configuración

1. `documentos/PdfPractica.java`
2. `documentos/PdfController.java`
3. `configuracion/ConfiguracionController.java`
4. `FacturadorApplication.java`

## Top-down — reconstrucción actual

1. `FacturadorApplication.java` — bosquejar la aplicación y las fronteras HTTP, sin pretender que el boceto arranque todavía.
2. `seguridad/SeguridadConfig.java` — definir las políticas de sesión, roles y CSRF.
3. `seguridad/SesionController.java` — definir los contratos de identidad y token.
4. `facturacion/FacturacionController.java` — bosquejar lectura de catálogo y vista previa.
5. `facturacion/BorradorController.java` — bosquejar el ciclo de borrador y versión.
6. `facturacion/EmisionController.java` — bosquejar confirmación idempotente y consulta.
7. `facturacion/HistorialController.java` — bosquejar consultas históricas.
8. `catalogo/AdministracionCatalogosController.java` — definir gestión de maestros.
9. `sri/SimuladorController.java` — definir los pasos locales del administrador.
10. `cobros/CobrosController.java` — definir cobros y consulta de saldo.
11. `facturacion/MonitorController.java` — definir indicadores.
12. `facturacion/CorreccionController.java` — definir corrección total local.
13. `documentos/PdfController.java` — definir descarga de práctica.
14. `configuracion/ConfiguracionController.java` — definir lectura y edición restringida.
15. `facturacion/VistaPreviaSolicitud.java`, `VistaPrevia.java`, `BorradorSolicitud.java`, `Borrador.java`, `EmisionSolicitud.java` y `FacturaEmitida.java` (todos en facturacion/) — concretar los contratos de entrada y salida.
16. Deducir las responsabilidades de los servicios de cada operación. Seguir las fases de Bottom-up para concretar cada archivo de dominio, repositorio y servicio, y para completar los colaboradores de seguridad y simulación.
17. Completar las entradas HTTP y el arranque. Revisar las pruebas de cada caso antes de ejecutar el sistema completo.

Los bocetos iniciales no tienen por qué compilar. La ruta no permite omitir los archivos enumerados en Bottom-up; la implementación de las capas internas se completa con ese orden. No sustituye la secuencia de migraciones SQL.

## Laboratorios normativos aislados

Dentro del mismo módulo están sri/ClaveAcceso.java, sri/MuestraXmlSri.java, sri/FirmaLaboratorio.java, sri/PruebaFirmaLaboratorio.java, sri/SoapSriLaboratorio.java y sri/PruebaSoapLaboratorio.java. Su ruta específica está en 04-normativa-sri/BUILD_ORDER.md. No se conectan a la emisión comercial ni a un servicio externo.

## Pruebas y ejecución

En src/test/java/com/mmdev/facturador, las pruebas de dominio y representación son dominio/CalculadoraFacturaTest.java, sri/ClaveAccesoTest.java, sri/XmlDemoTest.java y documentos/PdfPracticaTest.java. Ejecuta mvn test y sigue EJECUCION.md y 06-pruebas para la regresión HTTP. El sistema distribuido ya contiene todas las etapas: no se promete ejecutar un corte histórico aislado sin construir una copia deliberadamente reducida.

## Historial didáctico de incorporación de responsabilidades

Los pasos siguientes conservan la explicación original de cómo evolucionó el ejercicio. No son la ruta exclusiva de reconstrucción actual.

1. Linea.java: entrada de cálculo con cantidad, precio, descuento y tarifa resuelta por el servidor.
2. ResultadoLinea.java: instantánea de la operación.
3. Totales.java: agregados inmutables.
4. CalculadoraFactura.java: validaciones, redondeo y sumas.
5. CalculadoraFacturaTest.java: reconstruye primero los casos esperados; prueba los límites.

Maven usa Spring Boot 4 como base de dependencias, pero el cálculo puro no depende del framework.

## Conectar el cálculo con HTTP y PostgreSQL

6. Producto.java y Tarifa.java: registros devueltos por consultas.
7. CatalogoRepository.java: JdbcClient y parámetros SQL.
8. VistaPreviaSolicitud.java y VistaPrevia.java: contrato HTTP.
9. VistaPreviaService.java: selecciona precios y tarifas desde PostgreSQL y llama al cálculo puro.
10. FacturacionController.java: traduce HTTP a operaciones de aplicación.
11. FacturadorApplication.java y application.properties: arranque y conexión.
12. 06-pruebas/api-preview.py: comprueba una petición HTTP real.

Prepara antes una base desechable con los SQL de 01-postgresql. Ejecuta mvn spring-boot:run. El servidor solo escucha en localhost. En esta etapa conceptual se estudia lectura y cálculo; el proyecto final añade autenticación, emisión y escrituras en los pasos siguientes. Los siete SQL versionados son la única fuente del esquema; no se usa Flyway en este alcance.

## Borradores persistentes
13. Cliente.java y ClienteRepository.java: consulta de compradores.
14. LineaResuelta.java: referencia de producto y tarifa junto al cálculo.
15. BorradorSolicitud.java y Borrador.java: contratos de escritura y lectura.
16. BorradorRepository.java: cabecera, detalles e impuestos agrupados.
17. BorradorService.java: transacción y control de versión.
18. BorradorController.java: POST, GET y PUT.
19. 06-pruebas/api-borradores.py: comprobar conflicto concurrente y consistencia.

Aplica también 05_version_borrador.sql. La edición de un borrador recalcula precios actuales y tarifa de su fecha; no reserva secuenciales. Se conservarán precios definitivamente al emitir. En este corte todavía no se estudia la emisión; se incorpora en los pasos 20–24.

## Emisión local: no es autorización SRI
20. EmisionSolicitud.java y FacturaEmitida.java: contrato de confirmación y resultado.
21. EmisionRepository.java: FOR UPDATE, UPDATE RETURNING, comprobación de agregados, instantáneas JSONB y tarea persistente.
22. EmisionService.java: bloqueo, control de versión, idempotencia y transacción.
23. EmisionController.java: POST /api/facturas/{id}/emitir y GET /api/facturas/{id}.
24. 06-pruebas/api-emision.py: doble clic, dos facturas simultáneas y reversión del secuencial cuando falla la unicidad de clave.

La emisión acepta únicamente facturas de simulación, total positivo y una forma de pago ficticia. Si cambian precios o tarifas desde el último guardado, exige guardar y revisar otra vez. La comprobación corresponde a los datos observados durante la emisión; no es una autorización fiscal. En este corte la tarea queda persistida. Los pasos posteriores incorporan sesión y simulador manual; la firma estructural aislada no forma parte del motor de emisión. No existe un trabajador automático ni transmisión real. No desplegar comercialmente.

## Administrar datos maestros
25. AdministracionCatalogos.java: validaciones y escritura de clientes/productos mediante JdbcClient.
26. AdministracionCatalogosController.java: API de alta, edición y consulta administrativa.
27. 06-pruebas/api-catalogos.py: duplicados, baja lógica, cambio de precio y conservación histórica.

La baja modifica activo, no elimina registros relacionados. El código del producto y la identificación del cliente son inmutables en este ejercicio. Solo se aceptan identificadores ficticios y categorías de simulación. En el sistema final, Spring Security exige ADMIN para esta API. Es exclusiva del entorno local de aprendizaje.

## Historial
28. HistorialService.java: lectura coherente de cabecera, detalles y formas de pago. Usa instantáneas, no precios actuales.
29. HistorialController.java: consulta de los últimos cien documentos y detalle por identificador.

## Seguridad
30. SeguridadConfig.java: autenticación de sesión y permisos.
31. UsuariosDemo.java: crea hashes BCrypt a partir de variables FACTURADOR_ADMIN_PASSWORD y FACTURADOR_OPERADOR_PASSWORD (mínimo 12 caracteres).
32. SesionController.java: recuperar token CSRF e identidad.
33. api-seguridad.py y sesion_http.py: comprobar anónimo, roles, CSRF y logout.

Configura ambas variables antes del primer arranque de una base de práctica; las claves deben tener al menos 12 caracteres y no superar 72 bytes UTF-8. Los scripts usan esas mismas variables. No se sobrescriben hashes existentes. Solo loopback. Referencia: https://docs.spring.io/spring-security/reference/7.0/servlet/exploits/csrf.html

## Laboratorio tributario local
34. ClaveAcceso.java y prueba: módulo 11 de la ficha técnica, aislado de la simulación.
35. factura-demo.xsd y XmlDemo.java: generación StAX, escape, validación sin resolución externa.
36. 06_simulador.sql: recepción independiente e inmutable.
37. SimuladorSri.java: adaptador persistente y SHA-256.
38. DocumentosDemo.java: preparación, consulta antes de recibir y confirmación en transacciones separadas.
39. SimuladorController.java y api-simulador.py: pasos explícitos del administrador.

No se llama a SRI, no se firma XML y no se generan claves tributarias para datos ficticios. El simulador usa DEMO-id; AUTORIZADO solo describe una respuesta local. Una tarea PROCESANDO puede recuperarse al repetir el mismo escenario. El escenario RECHAZAR termina para análisis; no se implementa corrección y reenvío tributarios. La corrección total local posterior es otra operación.

## Cobros
40. CobrosService.java: bloqueo de cabecera, suma de pagos, validación de saldo, idempotencia y auditoría del operador.
41. CobrosController.java y api-cobros.py: consulta y registro, prueba de sobrepago concurrente.
No se modifica el XML ni la forma de pago declarada. Una respuesta repetida devuelve el saldo actual, que puede incluir pagos posteriores.

## Monitor y corrección local
42. MonitorController.java: agregados por fecha de documento, evitando multiplicar pagos.
43. CorreccionService.java y CorreccionController.java: corrección total local, serie propia, bloqueo compartido con cobros, auditoría y conservación del original.
44. api-correcciones.py: doble solicitud concurrente, permisos, factura pagada, saldo y estado rectificado.

## Representación documental PDF
45. PdfPractica.java: conversión de instantánea histórica a PDF paginado con Apache PDFBox 3.0.8. Genera desde cero, no interpreta archivos externos.
46. PdfController.java: respuesta application/pdf, descarga y no-store.
47. PdfPracticaTest.java: cien detalles, varias páginas, texto completo y marca de simulación en cada página.
48. api-pdf.py: descarga desde una ejecución real y conserva evidencia.

No es RIDE oficial; no contiene clave tributaria ni firma. La fuente estándar admite español y WinAnsi; se rechazan caracteres no representables en vez de alterar datos. Para un producto real debe incorporarse una fuente Unicode con licencia adecuada y revisarse el diseño contra la ficha SRI. Referencia: https://pdfbox.apache.org/3.0/getting-started.html

## Configuración
49. ConfiguracionController.java: lectura consistente de emisor, series, vigencias y ambiente; edición restringida de nombre y dirección ficticios. ADMIN exclusivamente. No se modifica el secuencial ni la identidad.
50. api-configuracion.py: permisos, validación, invariancia de series y comprobante histórico.
