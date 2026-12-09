# Cliente HTTP local — Spring Boot 4

## Objetivo

Una integración entre sistemas utiliza un contrato de comunicación para solicitar información a otro proceso. Una aplicación puede actuar como servidor ante su cliente y, durante la misma petición, como cliente de un proveedor. En la biblioteca de CodeTrace, consulta primero DOMINIO.md de este proyecto.

## Preparación

Trabaja en una copia independiente. Copia `pom.xml` como configuración; no es necesario mecanografiarlo. Utiliza Java 21 y Maven. La primera resolución de dependencias puede requerir Internet. Los nombres de abajo corresponden a la vista de estudio de CodeTrace; en el repositorio Maven original las fuentes y las pruebas están bajo src/main/java y src/test/java, respectivamente.

## Bottom-up

1. `LocalPartner.java` — Comprender el contrato de prueba /status.
2. `PartnerClient.java` — Implementar el adaptador HTTP saliente.
3. `PartnerController.java` — Exponer el contrato HTTP entrante y traducir fallos.
4. `PartnerApp.java` — Arrancar Spring.
5. `_pruebas/PartnerTest.java` — Comprobar respuesta y fallo con su propio stub.

## Top-down

1. `PartnerController.java` — Bosquejar GET /partner-status.
2. `PartnerClient.java` — Definir status() y el contrato saliente.
3. `LocalPartner.java` — Implementar el proveedor auxiliar manual.
4. `PartnerClient.java` — Completar configuración y timeouts.
5. `PartnerApp.java` — Preparar arranque.
6. `_pruebas/PartnerTest.java` — Verificar ambos resultados.

El boceto inicial puede no compilar. Completa todos los colaboradores antes de la comprobación integral.

## Híbrido

1. Ejecutar el socio local y comprobar READY.
2. Conectar RestClient y comprobar el contrato saliente.
3. Añadir controlador y comprobar respuesta normal y error.

## Resultado esperado

GET /partner-status devuelve HTTP 200 con JSON {"upstream":"READY"} cuando el socio funciona. Los fallos del socio se traducen a 502.

## Ejecución

### Pruebas automatizadas

`mvn test` inicia el stub de prueba en un puerto libre; no necesita LocalPartner manual.

### Demostración manual

1. Ejecuta `mvn compile` desde la raíz del proyecto.
2. En una terminal, ejecuta `java -cp target/classes labs.partner.LocalPartner` (puerto 8099).
3. En otra terminal, ejecuta `mvn spring-boot:run -Dspring-boot.run.main-class=labs.partner.PartnerApp` (puerto 8080 por defecto).
4. Consulta http://localhost:8080/partner-status. Detén el socio para comprobar el fallo 502. Detén ambos procesos con Ctrl+C.

No necesita PostgreSQL ni JavaFX.

## Diagrama explicativo

![Cliente HTTP local](http.svg)
