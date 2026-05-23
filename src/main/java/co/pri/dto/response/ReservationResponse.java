package co.pri.dto.response;

import co.pri.entity.ReservationStatus;
import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Outbound representation of a reservation exposed through the API.
 *
 * @param id           unique reservation identifier
 * @param customerName name of the customer
 * @param date         reservation date
 * @param time         reservation time
 * @param service      booked service description
 * @param status       current reservation status
 */
public record ReservationResponse(
        Long id,
        String customerName,
        LocalDate date,
        LocalTime time,
        String service,
        ReservationStatus status
) {}
