package co.dev.pavacca.reservation.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import co.dev.pavacca.reservation.dto.CreateReservationRequest;
import co.dev.pavacca.reservation.dto.ReservationResponse;
import co.dev.pavacca.reservation.entity.ReservationEntity;
import co.dev.pavacca.reservation.entity.ReservationStatus;
import co.dev.pavacca.reservation.exception.ReservationAlreadyCancelledException;
import co.dev.pavacca.reservation.exception.ReservationConflictException;
import co.dev.pavacca.reservation.exception.ReservationNotFoundException;
import co.dev.pavacca.reservation.repository.ReservationRespository;

@Service
public class ReservationService {

    private final ReservationRespository reservationRepository;

    /**
     * Creates the service with the required reservation repository.
     *
     * @param reservationRepository persistence layer for reservations
     */
    public ReservationService(ReservationRespository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    /**
     * Creates a reservation when no active reservation exists for the same date and time.
     *
     * @param request validated reservation data
     * @return the created reservation details
     * @throws ReservationConflictException if an active reservation already exists for the slot
     */
    @Transactional
    public ReservationResponse createReservation(CreateReservationRequest request) {
        if (reservationRepository.existsByDateAndTimeAndStatus(
                request.date(), request.time(), ReservationStatus.ACTIVO)) {
            throw new ReservationConflictException(
                    "An active reservation already exists for date " + request.date()
                            + " and time " + request.time());
        }

        ReservationEntity reservation = new ReservationEntity();
        reservation.setCustomerName(request.customerName());
        reservation.setDate(request.date());
        reservation.setTime(request.time());
        reservation.setService(request.service());
        reservation.setStatus(ReservationStatus.ACTIVO);

        ReservationEntity savedReservation = reservationRepository.save(reservation);
        return toResponse(savedReservation);
    }

    /**
     * Cancels an active reservation by its identifier.
     *
     * @param id reservation identifier
     * @return the cancelled reservation details
     * @throws ReservationNotFoundException if no reservation exists with the given id
     * @throws ReservationAlreadyCancelledException if the reservation is already cancelled
     */
    @Transactional
    public ReservationResponse cancelReservation(Long id) {
        ReservationEntity reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new ReservationNotFoundException(
                        "Reservation not found with id " + id));

        if (reservation.getStatus() == ReservationStatus.CANCELADA) {
            throw new ReservationAlreadyCancelledException(
                    "Reservation with id " + id + " is already cancelled");
        }

        reservation.setStatus(ReservationStatus.CANCELADA);
        return toResponse(reservation);
    }

    public List<ReservationResponse> getAllReservations() {
        return reservationRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }
    /**
     * Maps a reservation entity to its response representation.
     *
     * @param reservation persisted reservation entity
     * @return reservation response DTO
     */
    private ReservationResponse toResponse(ReservationEntity reservation) {
        return new ReservationResponse(
                reservation.getId(),
                reservation.getCustomerName(),
                reservation.getDate(),
                reservation.getTime(),
                reservation.getService(),
                reservation.getStatus());
    }
}
