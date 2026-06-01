package co.dev.pavacca.reservation.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Base exception for reservation business rule violations.
 */
@ResponseStatus(HttpStatus.BAD_REQUEST)
public class ReservationBusinessException extends RuntimeException {

    /**
     * Creates an exception with the given message.
     *
     * @param message detail describing the violated business rule
     */
    public ReservationBusinessException(String message) {
        super(message);
    }
}
