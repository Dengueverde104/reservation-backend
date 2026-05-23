package co.pri.exception;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Thrown when an active reservation already occupies the requested date and time.
 */
public class ReservationSlotNotAvailableException extends RuntimeException {

    /**
     * Creates an exception for an occupied reservation slot.
     *
     * @param date date of the conflicting slot
     * @param time time of the conflicting slot
     */
    public ReservationSlotNotAvailableException(LocalDate date, LocalTime time) {
        super("Reservation slot is not available for date " + date + " and time " + time);
    }
}
