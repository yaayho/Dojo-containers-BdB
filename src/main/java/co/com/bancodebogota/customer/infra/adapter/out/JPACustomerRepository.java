package co.com.bancodebogota.customer.infra.adapter.out;

import co.com.bancodebogota.customer.app.port.out.CustomerOutput;
import co.com.bancodebogota.customer.domain.Customer;

import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class JPACustomerRepository implements CustomerOutput {

    private final CustomerSpringDataRepository repository;

    public JPACustomerRepository(
            CustomerSpringDataRepository repository) {
        this.repository = repository;
    }

    @Override
    public Optional<Customer> findByUsername(String username) {
        return repository.findByUsername(username);
    }

    @Override
    public Optional<Customer> findById(Long id) {
        return repository.findById(id);
    }

    @Override
    public Customer save(Customer customer) {
        return repository.save(customer);
    }
}