package co.com.bancodebogota.movement.app.port.out;

import co.com.bancodebogota.movement.domain.Movement;

import java.util.List;
import java.util.Optional;

public interface MovementOutput {

    List<Movement> findAllByProductAndCustomer(
            Long productId,
            String username
    );

    Optional<Movement> findByIdAndCustomer(
            Long movementId,
            String username
    );

}