package co.com.bancodebogota.movement.app;

import co.com.bancodebogota.movement.app.port.in.MovementInput;
import co.com.bancodebogota.movement.app.port.out.MovementOutput;
import co.com.bancodebogota.movement.domain.Movement;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
@Transactional(readOnly = true)
public class MovementUseCase implements MovementInput {

    private final MovementOutput movementOutput;

    public MovementUseCase(MovementOutput movementOutput) {
        this.movementOutput = movementOutput;
    }

    @Override
    public List<Movement> findAllByProductAndCustomer(
            Long productId,
            String username) {

        return movementOutput.findAllByProductAndCustomer(
                productId,
                username
        );
    }

    @Override
    public Movement findByIdAndCustomer(
            Long movementId,
            String username) {

        return movementOutput.findByIdAndCustomer(
                        movementId,
                        username
                )
                .orElseThrow(() -> new ResponseStatusException(
                        NOT_FOUND,
                        "Movement not found"
                ));
    }
}