package co.com.bancodebogota.product.app.port.in;

import co.com.bancodebogota.product.domain.BankProduct;
import java.util.List;

public interface BankProductInput {

    List<BankProduct> findAllByCustomerUsername(String username);

    BankProduct findByIdAndCustomerUsername(Long productId, String username);

}