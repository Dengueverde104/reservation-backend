package co.pri.repository;

import co.pri.entity.ReservationEntity;
import co.pri.entity.ReservationStatus;
import java.time.LocalDate;
import java.time.LocalTime;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Persistence access for {@link ReservationEntity} records.
 */
public interface ReservationRepository extends JpaRepository<ReservationEntity, Long> {

    /**
     * Checks whether a reservation already exists for the given date and time.
     *
     * @param date reservation date
     * @param time reservation time
     * @return {@code true} if at least one reservation is stored for that slot
     */
    boolean existsByDateAndTime(LocalDate date, LocalTime time);

    /**
     * Checks whether a reservation with the given status exists for the date and time.
     *
     * @param date   reservation date
     * @param time   reservation time
     * @param status reservation status to match
     * @return {@code true} if a matching reservation exists
     */
    boolean existsByDateAndTimeAndStatus(LocalDate date, LocalTime time, ReservationStatus status);
}
