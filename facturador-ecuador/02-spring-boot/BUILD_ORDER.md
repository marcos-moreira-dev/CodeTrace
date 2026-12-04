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
