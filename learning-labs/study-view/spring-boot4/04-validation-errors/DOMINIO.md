# Validación y respuestas de error — dominio

## Conceptos y flujo

Una reserva expresa una solicitud de plazas para un cliente. En este ejemplo, el resultado es simulado: no hay calendario, asignación de recursos ni control de disponibilidad acumulada. La aceptación significa que los datos satisfacen las reglas locales, no que exista una reserva persistida.

BookingInput representa la solicitud y Booking el resultado. BookingService exige un cliente no vacío y entre una y seis plazas. InvalidBooking expresa un rechazo de dominio; BookingErrors traduce esa excepción y los errores de deserialización a respuestas HTTP coherentes.

Un JSON mal formado es distinto de un JSON legible con valores inválidos. El primero se rechaza al leer el cuerpo; el segundo alcanza el servicio. Ambos obtienen 400 mediante el advice, con códigos distintos. Se usa validación manual para estudiar el flujo, no Bean Validation.

## Siguiente paso

Abre BUILD_ORDER.md en la misma carpeta del árbol de CodeTrace para elegir un recorrido de construcción.
