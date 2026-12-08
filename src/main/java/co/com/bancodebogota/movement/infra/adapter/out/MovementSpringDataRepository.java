package co.com.bancodebogota.movement.infra.adapter.out;

import co.com.bancodebogota.movement.domain.Movement;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface MovementSpringDataRepository
        extends JpaRepository<Movement, Long> {

    List<Movement> findAllByProduct_IdAndProduct_Customer_Username(
            Long productId,
            String username
    );

    Optional<Movement> findByIdAndProduct_Customer_Username(
            Long movementId,
            String username
    );
}