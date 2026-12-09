# Validación y respuestas de error — Spring Boot 4

## Objetivo

Una reserva expresa una solicitud de plazas para un cliente. En este ejemplo, el resultado es simulado: no hay calendario, asignación de recursos ni control de disponibilidad acumulada. La aceptación significa que los datos satisfacen las reglas locales, no que exista una reserva persistida. En la biblioteca de CodeTrace, consulta primero DOMINIO.md de este proyecto.

## Preparación

Trabaja en una copia independiente. Copia `pom.xml` como configuración; no es necesario mecanografiarlo. Utiliza Java 21 y Maven. La primera resolución de dependencias puede requerir Internet. Los nombres de abajo corresponden a la vista de estudio de CodeTrace; en el repositorio Maven original las fuentes y las pruebas están bajo src/main/java y src/test/java, respectivamente.

## Bottom-up

1. `BookingInput.java` — Definir datos recibidos.
2. `Booking.java` — Definir el resultado válido.
3. `InvalidBooking.java` — Representar un rechazo de dominio.
4. `BookingService.java` — Validar y crear el resultado.
5. `BookingController.java` — Exponer POST /bookings.
6. `BookingErrors.java` — Traducir excepciones específicas.
7. `BookingApp.java` — Arrancar Spring.
8. `_pruebas/BookingTest.java` — Verificar casos HTTP.

## Top-down

1. `BookingController.java` — Bosquejar POST y los resultados 201/400.
2. `BookingInput.java` — Definir la entrada.
3. `Booking.java` — Definir el resultado.
4. `BookingService.java` — Bosquejar reserve y sus reglas.
5. `InvalidBooking.java` — Definir la excepción.
6. `BookingErrors.java` — Definir la representación HTTP de los errores.
7. `BookingService.java` — Completar validaciones.
8. `BookingApp.java` — Preparar arranque.
9. `_pruebas/BookingTest.java` — Comprobar aceptación y rechazo.

El boceto inicial puede no compilar. Completa todos los colaboradores antes de la comprobación integral.

## Híbrido

1. Probar el servicio con una solicitud válida y una inválida.
2. Conectar el controlador y comprobar 201.
3. Agregar el advice y comprobar INVALID_BOOKING e INVALID_JSON.

## Resultado esperado

Dos plazas se aceptan; nueve se rechazan. Un JSON truncado produce INVALID_JSON. No se exponen detalles internos de la excepción de lectura.

## Ejecución

Ejecuta `mvn test` desde la raíz del proyecto. Para explorar manualmente, ejecuta `mvn spring-boot:run`; detén con Ctrl+C. Las pruebas HTTP emplean puerto aleatorio.

No necesita PostgreSQL ni JavaFX.

## Diagrama explicativo

![Validación y respuestas de error](validacion.svg)
