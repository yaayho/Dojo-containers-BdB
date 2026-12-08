package co.com.bancodebogota.product.app.mapper;

import co.com.bancodebogota.common.dto.response.BankProductResponse;
import co.com.bancodebogota.product.domain.BankProduct;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class BankProductMapper {

    public BankProductResponse toResponse(BankProduct product) {
        return new BankProductResponse(
                product.getId(),
                product.getProductNumber(),
                product.getProductType(),
                product.getStatus(),
                product.getBalance()
        );
    }

    public List<BankProductResponse> toResponseList(
            List<BankProduct> products) {

        return products.stream()
                .map(this::toResponse)
                .toList();
    }
}