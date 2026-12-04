# Cliente HTTP local

## Objetivo

Distinguir un controlador que recibe HTTP de un adaptador que realiza HTTP saliente. Se utiliza RestClient y un servidor HTTP de prueba local, sin consumir Internet.

## Bottom-up

LocalPartner.java (contrato /status) → PartnerClient.java → PartnerController.java → PartnerApp.java → PartnerTest.java.

## Top-down

Esboza GET /partner-status; define qué devuelve el servidor externo simulado y el método status del adaptador.

## Híbrido

Prueba primero el socio local, después la llamada mediante RestClient y finalmente la ruta de entrada. La prueba arranca su propio servidor en un puerto libre y lo detiene.

## Ejecución manual

Ejecuta `mvn compile` y, en otra terminal, `java -cp target/classes labs.partner.LocalPartner`. En la terminal del proyecto ejecuta `mvn spring-boot:run -Dspring-boot.run.main-class=labs.partner.PartnerApp`. Consulta http://localhost:8080/partner-status. Detén ambos procesos con Ctrl+C.

## Reto

El socio responde READY. Si no está disponible, la ruta traduce el fallo a 502. Este ejemplo limita la dirección a localhost y no estudia reintentos, políticas adaptativas de timeout, autenticación ni tolerancia a fallos.

## Ejecución

Desde esta carpeta, `mvn test` y después `mvn spring-boot:run`. Las pruebas HTTP usan puerto aleatorio; detén la ejecución manual con Ctrl+C. Ningún proyecto necesita PostgreSQL. Trabaja en una copia.

## Diagrama explicativo

![http](http.svg)

El adaptador limita conexión y lectura a tres segundos para que un socio local defectuoso no bloquee indefinidamente la demostración.
