package co.com.bancodebogota.product.app.port.out;

import co.com.bancodebogota.product.domain.BankProduct;

import java.util.List;
import java.util.Optional;

public interface BankProductOutput {

    List<BankProduct> findAllByCustomerUsername(String username);

    Optional<BankProduct> findByIdAndCustomerUsername(
            Long productId,
            String username
    );

}