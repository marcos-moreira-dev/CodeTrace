# Validación y respuestas de error

## Objetivo

Separar datos de entrada, reglas de dominio y representación HTTP. La reserva es un resultado simulado, sin almacén. Se usa validación manual para estudiar primero el flujo; Bean Validation puede estudiarse después.

## Bottom-up

BookingInput y Booking → InvalidBooking → BookingService → BookingController → BookingErrors → BookingApp → BookingTest.

## Top-down

Define POST /bookings con 201 o 400. Esboza un error con code, field y message. Implementa las reglas y la traducción.

## Híbrido

Comprueba un caso válido y otro inválido en el servicio; conecta el controlador y añade el advice para no repetir catch en cada ruta.

## Reto

Dos plazas se aceptan, nueve se rechazan. Un JSON truncado produce INVALID_JSON. El controlador no muestra detalles internos de la excepción de lectura.

## Ejecución

Desde esta carpeta, `mvn test` y después `mvn spring-boot:run`. Las pruebas HTTP usan puerto aleatorio; detén la ejecución manual con Ctrl+C. Ningún proyecto necesita PostgreSQL. Trabaja en una copia.

## Diagrama explicativo

![validacion](validacion.svg)
