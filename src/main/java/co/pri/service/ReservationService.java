package co.pri.service;

import co.pri.dto.request.CreateReservationRequest;
import co.pri.dto.response.ReservationResponse;
import co.pri.entity.ReservationEntity;
import co.pri.entity.ReservationStatus;
import co.pri.exception.ReservationAlreadyCancelledException;
import co.pri.exception.ReservationNotFoundException;
import co.pri.exception.ReservationSlotNotAvailableException;
import co.pri.mapper.ReservationMapper;
import co.pri.repository.ReservationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Application service containing reservation business rules.
 */
@Service
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final ReservationMapper reservationMapper;

    /**
     * Creates the service with its required collaborators.
     *
     * @param reservationRepository persistence access for reservations
     * @param reservationMapper     entity-to-response mapper
     */
    public ReservationService(
            ReservationRepository reservationRepository, ReservationMapper reservationMapper) {
        this.reservationRepository = reservationRepository;
        this.reservationMapper = reservationMapper;
    }

    /**
     * Creates a reservation when no other active reservation exists for the same date and time.
     *
     * @param request reservation data from the client
     * @return the created reservation
     * @throws ReservationSlotNotAvailableException if an active reservation already occupies the slot
     */
    @Transactional
    public ReservationResponse createReservation(CreateReservationRequest request) {
        if (reservationRepository.existsByDateAndTimeAndStatus(
                request.date(), request.time(), ReservationStatus.ACTIVE)) {
            throw new ReservationSlotNotAvailableException(request.date(), request.time());
        }

        var entity = new ReservationEntity();
        entity.setCustomerName(request.customerName());
        entity.setDate(request.date());
        entity.setTime(request.time());
        entity.setService(request.service());
        entity.setStatus(ReservationStatus.ACTIVE);

        var saved = reservationRepository.save(entity);
        return reservationMapper.toResponse(saved);
    }

    /**
     * Cancels an existing reservation by its identifier.
     *
     * @param id unique reservation identifier
     * @throws ReservationNotFoundException         if no reservation exists for the given id
     * @throws ReservationAlreadyCancelledException if the reservation is already cancelled
     */
    @Transactional
    public void cancelReservation(Long id) {
        var entity = reservationRepository
                .findById(id)
                .orElseThrow(() -> new ReservationNotFoundException(id));

        if (entity.getStatus() == ReservationStatus.CANCELLED) {
            throw new ReservationAlreadyCancelledException(id);
        }

        entity.setStatus(ReservationStatus.CANCELLED);
        reservationRepository.save(entity);
    }
}
