package co.com.bancodebogota.common.dto.response;

public record CsrfResponse(
        String token,
        String headerName
) {
}