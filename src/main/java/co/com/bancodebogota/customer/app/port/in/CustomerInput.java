package co.com.bancodebogota.customer.app.port.in;

import co.com.bancodebogota.customer.domain.Customer;

public interface CustomerInput {

    Customer findByUsername(String username);

}