package co.dev.pavacca.reservation.repository;

import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.data.jpa.repository.JpaRepository;

import co.dev.pavacca.reservation.entity.ReservationEntity;
import co.dev.pavacca.reservation.entity.ReservationStatus;

public interface ReservationRespository extends JpaRepository<ReservationEntity, Long> {

    /**
     * Checks whether a reservation exists for the given date and time.
     *
     * @param date reservation date
     * @param time reservation time
     * @return {@code true} if a matching reservation exists
     */
    boolean existsByDateAndTime(LocalDate date, LocalTime time);

    /**
     * Checks whether a reservation exists for the given date, time, and status.
     *
     * @param date reservation date
     * @param time reservation time
     * @param status reservation status
     * @return {@code true} if a matching reservation exists
     */
    boolean existsByDateAndTimeAndStatus(LocalDate date, LocalTime time, ReservationStatus status);
}
