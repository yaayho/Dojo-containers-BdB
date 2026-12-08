package co.com.bancodebogota.security.infra.adapter.in;

import co.com.bancodebogota.common.dto.response.CsrfResponse;

import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
public class RESTCsrf {

    @GetMapping("/csrf")
    public CsrfResponse getCsrfToken(CsrfToken csrfToken) {

        return new CsrfResponse(
                csrfToken.getToken(),
                csrfToken.getHeaderName()
        );
    }
}