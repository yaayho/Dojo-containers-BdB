package co.com.bancodebogota.movement.infra.adapter.in;

import co.com.bancodebogota.common.dto.response.MovementResponse;
import co.com.bancodebogota.movement.app.mapper.MovementMapper;
import co.com.bancodebogota.movement.app.port.in.MovementInput;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/movements")
public class RESTMovement {

    private final MovementInput movementInput;
    private final MovementMapper movementMapper;

    public RESTMovement(
            MovementInput movementInput,
            MovementMapper movementMapper) {
        this.movementInput = movementInput;
        this.movementMapper = movementMapper;
    }

    @GetMapping("/{movementId}")
    public MovementResponse findMovement(
            @PathVariable Long movementId,
            Authentication authentication) {

        return movementMapper.toResponse(
                movementInput.findByIdAndCustomer(
                        movementId,
                        authentication.getName()
                )
        );
    }
}