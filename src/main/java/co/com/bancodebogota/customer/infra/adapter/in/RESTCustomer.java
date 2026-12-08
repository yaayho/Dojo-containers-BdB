package co.com.bancodebogota.customer.infra.adapter.in;

import co.com.bancodebogota.common.dto.response.CustomerResponse;
import co.com.bancodebogota.customer.app.mapper.CustomerMapper;
import co.com.bancodebogota.customer.app.port.in.CustomerInput;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/customers")
public class RESTCustomer {

    private final CustomerInput customerInput;
    private final CustomerMapper customerMapper;

    public RESTCustomer(
            CustomerInput customerInput,
            CustomerMapper customerMapper) {
        this.customerInput = customerInput;
        this.customerMapper = customerMapper;
    }

    @GetMapping("/me")
    public CustomerResponse getMyProfile(Authentication authentication) {

        return customerMapper.toResponse(
                customerInput.findByUsername(authentication.getName())
        );
    }
}