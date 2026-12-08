package co.com.bancodebogota.customer.app.port.out;

import co.com.bancodebogota.customer.domain.Customer;

import java.util.Optional;

public interface CustomerOutput {

    Optional<Customer> findByUsername(String username);

    Optional<Customer> findById(Long id);

    Customer save(Customer customer);

}