package labs.booking;

import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.*;

/** Converts specific failures into a small, consistent API response. */
@RestControllerAdvice
public class BookingErrors {
    public record ErrorBody(String code, String field, String message) {}

    @ExceptionHandler(InvalidBooking.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorBody invalid(InvalidBooking ex) {
        return new ErrorBody("INVALID_BOOKING", ex.field(), ex.getMessage());
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorBody malformed() {
        return new ErrorBody("INVALID_JSON", "body", "Invalid request body");
    }
}
