# Núcleo Java del futuro backend Spring Boot

1. Linea.java: entrada de cálculo con cantidad, precio, descuento y tarifa resuelta por el servidor.
2. ResultadoLinea.java: instantánea de la operación.
3. Totales.java: agregados inmutables.
4. CalculadoraFactura.java: validaciones, redondeo y sumas.
5. CalculadoraFacturaTest.java: reconstruye primero los casos esperados; prueba los límites.

Maven usa Spring Boot 4 como base de dependencias, pero el cálculo puro no depende del framework. ## Conectar el cálculo con HTTP y PostgreSQL

6. Producto.java y Tarifa.java: registros devueltos por consultas.
7. CatalogoRepository.java: JdbcClient y parámetros SQL.
8. VistaPreviaSolicitud.java y VistaPrevia.java: contrato HTTP.
9. VistaPreviaService.java: selecciona precios y tarifas desde PostgreSQL y llama al cálculo puro.
10. FacturacionController.java: traduce HTTP a operaciones de aplicación.
11. FacturadorApplication.java y application.properties: arranque y conexión.
12. 06-pruebas/api-preview.py: comprueba una petición HTTP real.

Prepara antes una base desechable con los SQL de 01-postgresql. Ejecuta mvn spring-boot:run. El servidor solo escucha en localhost; esta etapa es de lectura y cálculo, sin autenticación, emisión ni escrituras. Flyway se incorporará cuando se establezca la estrategia de migraciones; los SQL actuales son la única fuente del esquema.

## Borradores persistentes
13. Cliente.java y ClienteRepository.java: consulta de compradores.
14. LineaResuelta.java: referencia de producto y tarifa junto al cálculo.
15. BorradorSolicitud.java y Borrador.java: contratos de escritura y lectura.
16. BorradorRepository.java: cabecera, detalles e impuestos agrupados.
17. BorradorService.java: transacción y control de versión.
18. BorradorController.java: POST, GET y PUT.
19. 06-pruebas/api-borradores.py: comprobar conflicto concurrente y consistencia.

Aplica también 05_version_borrador.sql. La edición de un borrador recalcula precios actuales y tarifa de su fecha; no reserva secuenciales. Se conservarán precios definitivamente al emitir. No se permite facturar todavía.

## Emisión local: no es autorización SRI
20. EmisionSolicitud.java y FacturaEmitida.java: contrato de confirmación y resultado.
21. EmisionRepository.java: FOR UPDATE, UPDATE RETURNING, comprobación de agregados, instantáneas JSONB y tarea persistente.
22. EmisionService.java: bloqueo, control de versión, idempotencia y transacción.
23. EmisionController.java: POST /api/facturas/{id}/emitir y GET /api/facturas/{id}.
24. 06-pruebas/api-emision.py: doble clic, dos facturas simultáneas y reversión del secuencial cuando falla la unicidad de clave.

La emisión acepta únicamente facturas de simulación, total positivo y una forma de pago ficticia. Si cambian precios o tarifas desde el último guardado, exige guardar y revisar otra vez. La comprobación corresponde a los datos observados durante la emisión; no es una autorización fiscal. No existe aún un trabajador que procese la tarea, ni XML, firma o autorización. El backend continúa restringido a loopback sin autenticación; no desplegar.

## Administrar datos maestros
25. AdministracionCatalogos.java: validaciones y escritura de clientes/productos mediante JdbcClient.
26. AdministracionCatalogosController.java: API de alta, edición y consulta administrativa.
27. 06-pruebas/api-catalogos.py: duplicados, baja lógica, cambio de precio y conservación histórica.

La baja modifica activo, no elimina registros relacionados. El código del producto y la identificación del cliente son inmutables en este ejercicio. Solo se aceptan identificadores ficticios y categorías de simulación. Esta API aún no tiene autenticación; es exclusiva del entorno local de aprendizaje. Los permisos de administrador se incorporarán antes de cualquier despliegue.

## Historial
28. HistorialService.java: lectura coherente de cabecera, detalles y formas de pago. Usa instantáneas, no precios actuales.
29. HistorialController.java: consulta de los últimos cien documentos y detalle por identificador.

## Seguridad
30. SeguridadConfig.java: autenticación de sesión y permisos.
31. UsuariosDemo.java: crea hashes BCrypt a partir de variables FACTURADOR_ADMIN_PASSWORD y FACTURADOR_OPERADOR_PASSWORD (mínimo 12 caracteres).
32. SesionController.java: recuperar token CSRF e identidad.
33. api-seguridad.py y sesion_http.py: comprobar anónimo, roles, CSRF y logout.

Configura ambas variables antes del primer arranque de una base de práctica. Los scripts usan esas mismas variables. No se sobrescriben hashes existentes. Solo loopback. Referencia: https://docs.spring.io/spring-security/reference/7.0/servlet/exploits/csrf.html

## Laboratorio tributario local
34. ClaveAcceso.java y prueba: módulo 11 de la ficha técnica, aislado de la simulación.
35. factura-demo.xsd y XmlDemo.java: generación StAX, escape, validación sin resolución externa.
36. 06_simulador.sql: recepción independiente e inmutable.
37. SimuladorSri.java: adaptador persistente y SHA-256.
38. DocumentosDemo.java: preparación, consulta antes de recibir y confirmación en transacciones separadas.
39. SimuladorController.java y api-simulador.py: pasos explícitos del administrador.

No se llama a SRI, no se firma XML y no se generan claves tributarias para datos ficticios. El simulador usa DEMO-id; AUTORIZADO solo describe una respuesta local. Una tarea PROCESANDO puede recuperarse al repetir el mismo escenario. El escenario RECHAZAR termina para análisis, sin mecanismo de corrección aún.

## Cobros
40. CobrosService.java: bloqueo de cabecera, suma de pagos, validación de saldo, idempotencia y auditoría del operador.
41. CobrosController.java y api-cobros.py: consulta y registro, prueba de sobrepago concurrente.
No se modifica el XML ni la forma de pago declarada. Una respuesta repetida devuelve el saldo actual, que puede incluir pagos posteriores.

42. MonitorController.java: agregados por fecha de documento, evitando multiplicar pagos.
43. CorreccionService.java y CorreccionController.java: corrección total local, serie propia, bloqueo compartido con cobros, auditoría y conservación del original.
44. api-correcciones.py: doble solicitud concurrente, permisos, factura pagada, saldo y estado rectificado.

## Representación documental PDF
45. PdfPractica.java: conversión de instantánea histórica a PDF paginado con Apache PDFBox 3.0.8. Genera desde cero, no interpreta archivos externos.
46. PdfController.java: respuesta application/pdf, descarga y no-store.
47. PdfPracticaTest.java: cien detalles, varias páginas, texto completo y marca de simulación en cada página.
48. api-pdf.py: descarga desde una ejecución real y conserva evidencia.

No es RIDE oficial; no contiene clave tributaria ni firma. La fuente estándar admite español y WinAnsi; se rechazan caracteres no representables en vez de alterar datos. Para un producto real debe incorporarse una fuente Unicode con licencia adecuada y revisarse el diseño contra la ficha SRI. Referencia: https://pdfbox.apache.org/3.0/getting-started.html

49. ConfiguracionController.java: lectura consistente de emisor, series, vigencias y ambiente; edición restringida de nombre y dirección ficticios. ADMIN exclusivamente. No se modifica el secuencial ni la identidad.
50. api-configuracion.py: permisos, validación, invariancia de series y comprobante histórico.
