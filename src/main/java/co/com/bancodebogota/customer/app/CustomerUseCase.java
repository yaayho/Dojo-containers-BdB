package co.com.bancodebogota.customer.app;

import co.com.bancodebogota.customer.app.port.in.CustomerInput;
import co.com.bancodebogota.customer.app.port.out.CustomerOutput;
import co.com.bancodebogota.customer.domain.Customer;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
@Transactional(readOnly = true)
public class CustomerUseCase implements CustomerInput {

    private final CustomerOutput customerOutput;

    public CustomerUseCase(CustomerOutput customerOutput) {
        this.customerOutput = customerOutput;
    }

    @Override
    public Customer findByUsername(String username) {
        return customerOutput.findByUsername(username)
                .orElseThrow(() -> new ResponseStatusException(
                        NOT_FOUND,
                        "Customer not found"
                ));
    }
}