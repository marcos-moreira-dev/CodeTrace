package labs.booking;

import org.springframework.stereotype.Service;

// Registra el servicio como bean; su alcance por defecto es singleton.
@Service
public class BookingService {
    public Booking reserve(BookingInput input) {
        if (input.customer() == null || input.customer().isBlank()) {
            throw new InvalidBooking("customer", "Customer is required");
        }
        if (input.seats() < 1 || input.seats() > 6) {
            throw new InvalidBooking("seats", "Seats must be between 1 and 6");
        }
        return new Booking(input.customer().strip(), input.seats());
    }
}
