package co.dev.pavacca.reservation.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Thrown when attempting to create a reservation for a date and time that is already booked.
 */
@ResponseStatus(HttpStatus.CONFLICT)
public class ReservationConflictException extends ReservationBusinessException {

    /**
     * Creates an exception for a conflicting reservation slot.
     *
     * @param message detail describing the conflict
     */
    public ReservationConflictException(String message) {
        super(message);
    }
}
