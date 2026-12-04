# Núcleo Java del futuro backend Spring Boot

1. Linea.java: entrada de cálculo con cantidad, precio, descuento y tarifa resuelta por el servidor.
2. ResultadoLinea.java: instantánea de la operación.
3. Totales.java: agregados inmutables.
4. CalculadoraFactura.java: validaciones, redondeo y sumas.
5. CalculadoraFacturaTest.java: reconstruye primero los casos esperados; prueba los límites.

Maven usa Spring Boot 4 como base de dependencias, pero el cálculo puro no depende del framework. Aún no existe un servidor HTTP. El siguiente módulo añadirá JDBC, Flyway y API REST; no se duplicará este núcleo.
