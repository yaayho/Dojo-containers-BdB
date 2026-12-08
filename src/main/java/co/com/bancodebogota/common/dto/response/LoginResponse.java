package co.com.bancodebogota.common.dto.response;

public record LoginResponse(
        String username,
        boolean authenticated
) {
}