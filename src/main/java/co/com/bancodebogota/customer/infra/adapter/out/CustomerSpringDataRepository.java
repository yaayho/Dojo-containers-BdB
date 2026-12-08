package co.com.bancodebogota.customer.infra.adapter.out;

import co.com.bancodebogota.customer.domain.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface CustomerSpringDataRepository
        extends JpaRepository<Customer, Long> {

    Optional<Customer> findByUsername(String username);

}