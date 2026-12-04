# Facturador electrónico — Ecuador

Proyecto integral de CodeTrace 0.6.0. Delta Informática es una empresa ficticia. Estudia el dominio comercial, los contratos entre capas y el tratamiento de fallos. No es un facturador autorizado por el SRI.

## Inicio
Lee 00-dominio y BUILD_ORDER.md. PostgreSQL contiene 17 tablas, incluidas las de recepción ficticia. Java usa Spring Boot 4, JDBC, BigDecimal y sesiones con roles; Angular 22 presenta el espacio administrativo.

## Alcance actual
Borradores, emisión transaccional local, catálogos, historial, laboratorio tributario con XSD propio, cobros, corrección total local, monitor, PDF de práctica y configuración. Consulta ESTADO.md para distinguir implementación y pruebas aprobadas. La configuración muestra las series y tarifas ficticias sin permitir su modificación.

## Límites
La emisión real está bloqueada. No hay XML oficial firmado, nota de crédito electrónica autorizada, ni conexión a certificación. La clave de acceso se estudia aisladamente. No introducir datos personales, certificados ni contraseñas reales; usa una base desechable. Las tarifas y los resultados tributarios del laboratorio son ficticios. La integración de la categoría CodeTrace sigue pendiente.

## Ejecución
Aplica los siete SQL de 01-postgresql en el orden de sus nombres, en una base vacía de estudio. Configura FACTURADOR_DB_URL, FACTURADOR_DB_USER, FACTURADOR_DB_PASSWORD y las dos claves de usuarios demo (12 caracteres como mínimo). Ejecuta Maven en 02-spring-boot y npm install / npm start en 03-angular. El servidor se limita a loopback. Las dependencias deben descargarse previamente para ejecutar sin conexión.
