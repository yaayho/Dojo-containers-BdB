package co.com.bancodebogota.customer.app.mapper;

import co.com.bancodebogota.common.dto.response.CustomerResponse;
import co.com.bancodebogota.customer.domain.Customer;

import org.springframework.stereotype.Component;

@Component
public class CustomerMapper {

    public CustomerResponse toResponse(Customer customer) {
        return new CustomerResponse(
                customer.getId(),
                customer.getIdentification(),
                customer.getFullName(),
                customer.getEmail(),
                customer.getUsername(),
                customer.isActive()
        );
    }
}