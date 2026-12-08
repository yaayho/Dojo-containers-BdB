package co.com.bancodebogota.product.app;

import co.com.bancodebogota.product.app.port.in.BankProductInput;
import co.com.bancodebogota.product.app.port.out.BankProductOutput;
import co.com.bancodebogota.product.domain.BankProduct;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
@Transactional(readOnly = true)
public class BankProductUseCase implements BankProductInput {

    private final BankProductOutput bankProductOutput;

    public BankProductUseCase(BankProductOutput bankProductOutput) {
        this.bankProductOutput = bankProductOutput;
    }

    @Override
    public List<BankProduct> findAllByCustomerUsername(String username) {
        return bankProductOutput.findAllByCustomerUsername(username);
    }

    @Override
    public BankProduct findByIdAndCustomerUsername(
            Long productId,
            String username) {

        return bankProductOutput
                .findByIdAndCustomerUsername(productId, username)
                .orElseThrow(() -> new ResponseStatusException(
                        NOT_FOUND,
                        "Bank product not found"
                ));
    }
}