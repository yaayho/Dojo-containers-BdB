package co.com.bancodebogota.movement.app.mapper;

import co.com.bancodebogota.common.dto.response.MovementResponse;
import co.com.bancodebogota.movement.domain.Movement;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class MovementMapper {

    public MovementResponse toResponse(Movement movement) {
        return new MovementResponse(
                movement.getId(),
                movement.getMovementDate(),
                movement.getDescription(),
                movement.getMovementType(),
                movement.getAmount(),
                movement.getBalanceAfter()
        );
    }

    public List<MovementResponse> toResponseList(
            List<Movement> movements) {

        return movements.stream()
                .map(this::toResponse)
                .toList();
    }
}