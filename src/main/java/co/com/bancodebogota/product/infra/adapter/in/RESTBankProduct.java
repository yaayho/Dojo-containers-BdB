package co.com.bancodebogota.product.infra.adapter.in;

import co.com.bancodebogota.common.dto.response.BankProductResponse;
import co.com.bancodebogota.common.dto.response.MovementResponse;
import co.com.bancodebogota.movement.app.mapper.MovementMapper;
import co.com.bancodebogota.movement.app.port.in.MovementInput;
import co.com.bancodebogota.product.app.mapper.BankProductMapper;
import co.com.bancodebogota.product.app.port.in.BankProductInput;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
public class RESTBankProduct {

    private final BankProductInput bankProductInput;
    private final BankProductMapper bankProductMapper;
    private final MovementInput movementInput;
    private final MovementMapper movementMapper;

    public RESTBankProduct(
            BankProductInput bankProductInput,
            BankProductMapper bankProductMapper,
            MovementInput movementInput,
            MovementMapper movementMapper) {

        this.bankProductInput = bankProductInput;
        this.bankProductMapper = bankProductMapper;
        this.movementInput = movementInput;
        this.movementMapper = movementMapper;
    }

    @GetMapping
    public List<BankProductResponse> findMyProducts(
            Authentication authentication) {

        return bankProductMapper.toResponseList(
                bankProductInput.findAllByCustomerUsername(
                        authentication.getName()
                )
        );
    }

    @GetMapping("/{productId}")
    public BankProductResponse findProduct(
            @PathVariable Long productId,
            Authentication authentication) {

        return bankProductMapper.toResponse(
                bankProductInput.findByIdAndCustomerUsername(
                        productId,
                        authentication.getName()
                )
        );
    }

    @GetMapping("/{productId}/movements")
    public List<MovementResponse> findProductMovements(
            @PathVariable Long productId,
            Authentication authentication) {

        return movementMapper.toResponseList(
                movementInput.findAllByProductAndCustomer(
                        productId,
                        authentication.getName()
                )
        );
    }
}