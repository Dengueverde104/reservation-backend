package co.pri.exception;

/**
 * Thrown when no reservation exists for the requested identifier.
 */
public class ReservationNotFoundException extends RuntimeException {

    /**
     * Creates an exception for a missing reservation.
     *
     * @param id identifier that was not found
     */
    public ReservationNotFoundException(Long id) {
        super("Reservation not found with id: " + id);
    }
}
