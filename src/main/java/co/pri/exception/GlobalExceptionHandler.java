package co.pri.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * Maps domain exceptions to HTTP problem-detail-style responses.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Handles missing reservation errors.
     *
     * @param ex thrown when the reservation id does not exist
     * @return 404 response with problem details
     */
    @ExceptionHandler(ReservationNotFoundException.class)
    public ResponseEntity<ProblemDetailResponse> handleNotFound(ReservationNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ProblemDetailResponse("Not Found", ex.getMessage(), HttpStatus.NOT_FOUND.value()));
    }

    /**
     * Handles slot conflict errors during reservation creation.
     *
     * @param ex thrown when the date and time are already booked
     * @return 409 response with problem details
     */
    @ExceptionHandler(ReservationSlotNotAvailableException.class)
    public ResponseEntity<ProblemDetailResponse> handleSlotNotAvailable(
            ReservationSlotNotAvailableException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(new ProblemDetailResponse("Conflict", ex.getMessage(), HttpStatus.CONFLICT.value()));
    }

    /**
     * Handles invalid cancel operations on already cancelled reservations.
     *
     * @param ex thrown when cancel is requested for a cancelled reservation
     * @return 409 response with problem details
     */
    @ExceptionHandler(ReservationAlreadyCancelledException.class)
    public ResponseEntity<ProblemDetailResponse> handleAlreadyCancelled(
            ReservationAlreadyCancelledException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(new ProblemDetailResponse("Conflict", ex.getMessage(), HttpStatus.CONFLICT.value()));
    }
}
