package labs.booking;

/** Expected domain rejection, carrying the field that failed validation. */
public class InvalidBooking extends RuntimeException {
    private final String field;

    public InvalidBooking(String field, String message) {
        super(message);
        this.field = field;
    }

    public String field() {
        return field;
    }
}
