package co.com.bancodebogota.common.dto.response;

public record CustomerResponse(
        Long id,
        String identification,
        String fullName,
        String email,
        String username,
        boolean active
) {
}