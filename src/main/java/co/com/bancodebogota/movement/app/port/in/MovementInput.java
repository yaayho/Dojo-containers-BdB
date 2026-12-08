package co.com.bancodebogota.movement.app.port.in;

import co.com.bancodebogota.movement.domain.Movement;

import java.util.List;

public interface MovementInput {

    List<Movement> findAllByProductAndCustomer(
            Long productId,
            String username
    );

    Movement findByIdAndCustomer(
            Long movementId,
            String username
    );

}