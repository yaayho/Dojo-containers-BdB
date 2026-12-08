package co.com.bancodebogota.common.dto.response;

import co.com.bancodebogota.product.domain.ProductStatus;
import co.com.bancodebogota.product.domain.ProductType;

import java.math.BigDecimal;

public record BankProductResponse(
        Long id,
        String productNumber,
        ProductType productType,
        ProductStatus status,
        BigDecimal balance
) {
}