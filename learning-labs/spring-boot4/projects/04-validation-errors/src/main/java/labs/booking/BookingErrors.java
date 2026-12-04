package labs.booking;

import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.*;

/** Converts specific failures into a small, consistent API response. */
// Centraliza el tratamiento de excepciones de los controladores REST.
@RestControllerAdvice
public class BookingErrors {
    public record ErrorBody(String code, String field, String message) {}

    // Asocia esta excepción con un método que construye una respuesta de error.
    @ExceptionHandler(InvalidBooking.class)
    // Fija el código de estado HTTP de la respuesta.
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorBody invalid(InvalidBooking ex) {
        return new ErrorBody("INVALID_BOOKING", ex.field(), ex.getMessage());
    }

    // Captura un cuerpo HTTP que no pudo deserializarse.
    @ExceptionHandler(HttpMessageNotReadableException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorBody malformed() {
        return new ErrorBody("INVALID_JSON", "body", "Invalid request body");
    }
}
