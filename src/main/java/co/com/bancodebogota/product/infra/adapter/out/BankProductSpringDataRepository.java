package co.com.bancodebogota.product.infra.adapter.out;

import co.com.bancodebogota.product.domain.BankProduct;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BankProductSpringDataRepository
        extends JpaRepository<BankProduct, Long> {

    List<BankProduct> findAllByCustomer_Username(String username);

    Optional<BankProduct> findByIdAndCustomer_Username(
            Long id,
            String username
    );
}