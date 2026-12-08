package co.com.bancodebogota.movement.infra.adapter.out;

import co.com.bancodebogota.movement.app.port.out.MovementOutput;
import co.com.bancodebogota.movement.domain.Movement;

import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class JPAMovementRepository implements MovementOutput {

    private final MovementSpringDataRepository repository;

    public JPAMovementRepository(
            MovementSpringDataRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Movement> findAllByProductAndCustomer(
            Long productId,
            String username) {

        return repository
                .findAllByProduct_IdAndProduct_Customer_Username(
                        productId,
                        username
                );
    }

    @Override
    public Optional<Movement> findByIdAndCustomer(
            Long movementId,
            String username) {

        return repository.findByIdAndProduct_Customer_Username(
                movementId,
                username
        );
    }
}