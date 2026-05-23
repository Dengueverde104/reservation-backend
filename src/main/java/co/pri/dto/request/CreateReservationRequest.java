package co.pri.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Inbound data required to create a new reservation.
 *
 * @param customerName name of the customer making the reservation
 * @param date         reservation date
 * @param time         reservation time
 * @param service      booked service description
 */
public record CreateReservationRequest(
        @NotBlank String customerName,
        @NotNull LocalDate date,
        @NotNull LocalTime time,
        @NotBlank String service
) {}
