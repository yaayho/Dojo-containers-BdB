package co.com.bancodebogota.product.infra.adapter.out;

import co.com.bancodebogota.product.app.port.out.BankProductOutput;
import co.com.bancodebogota.product.domain.BankProduct;

import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class JPABankProductRepository implements BankProductOutput {

    private final BankProductSpringDataRepository repository;

    public JPABankProductRepository(
            BankProductSpringDataRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<BankProduct> findAllByCustomerUsername(String username) {
        return repository.findAllByCustomer_Username(username);
    }

    @Override
    public Optional<BankProduct> findByIdAndCustomerUsername(
            Long productId,
            String username) {

        return repository.findByIdAndCustomer_Username(
                productId,
                username
        );
    }
}