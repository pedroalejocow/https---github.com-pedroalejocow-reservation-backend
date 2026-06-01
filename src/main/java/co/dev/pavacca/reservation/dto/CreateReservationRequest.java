package co.dev.pavacca.reservation.dto;

import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * Request payload for creating a new reservation.
 *
 * @param customerName name of the customer making the reservation
 * @param date reservation date
 * @param time reservation time
 * @param service requested service
 */
public record CreateReservationRequest(
        @NotBlank String customerName,
        @NotNull LocalDate date,
        @NotNull LocalTime time,
        @NotBlank String service
) {
}
