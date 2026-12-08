package co.com.bancodebogota.common.dto.response;

import co.com.bancodebogota.movement.domain.MovementType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record MovementResponse(
        Long id,
        LocalDateTime movementDate,
        String description,
        MovementType movementType,
        BigDecimal amount,
        BigDecimal balanceAfter
) {
}