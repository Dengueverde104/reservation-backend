package co.pri.mapper;

import co.pri.dto.response.ReservationResponse;
import co.pri.entity.ReservationEntity;
import org.springframework.stereotype.Component;

/**
 * Maps {@link ReservationEntity} instances to API response records.
 */
@Component
public class ReservationMapper {

    /**
     * Converts a persisted reservation entity into its API response form.
     *
     * @param entity persisted reservation
     * @return API response for the given entity
     */
    public ReservationResponse toResponse(ReservationEntity entity) {
        return new ReservationResponse(
                entity.getId(),
                entity.getCustomerName(),
                entity.getDate(),
                entity.getTime(),
                entity.getService(),
                entity.getStatus()
        );
    }
}
