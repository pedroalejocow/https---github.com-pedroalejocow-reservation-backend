package co.dev.pavacca.reservation.dto;

import java.time.LocalDate;
import java.time.LocalTime;

import co.dev.pavacca.reservation.entity.ReservationStatus;

/**
 * Reservation details returned by the service layer.
 *
 * @param id reservation identifier
 * @param customerName name of the customer
 * @param date reservation date
 * @param time reservation time
 * @param service requested service
 * @param status current reservation status
 */
public record ReservationResponse(
        Long id,
        String customerName,
        LocalDate date,
        LocalTime time,
        String service,
        ReservationStatus status
) {
}
