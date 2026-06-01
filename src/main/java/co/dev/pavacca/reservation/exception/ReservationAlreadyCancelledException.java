package co.dev.pavacca.reservation.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Thrown when attempting to cancel a reservation that is already cancelled.
 */
@ResponseStatus(HttpStatus.BAD_REQUEST)
public class ReservationAlreadyCancelledException extends ReservationBusinessException {

    /**
     * Creates an exception for an already cancelled reservation.
     *
     * @param message detail describing the invalid cancellation attempt
     */
    public ReservationAlreadyCancelledException(String message) {
        super(message);
    }
}
