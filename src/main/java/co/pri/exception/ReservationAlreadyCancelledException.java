package co.pri.exception;

/**
 * Thrown when a cancel operation is requested for a reservation that is already cancelled.
 */
public class ReservationAlreadyCancelledException extends RuntimeException {

    /**
     * Creates an exception for a reservation that is already cancelled.
     *
     * @param id identifier of the reservation
     */
    public ReservationAlreadyCancelledException(Long id) {
        super("Reservation with id " + id + " is already cancelled");
    }
}
