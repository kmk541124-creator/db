package me.kimmukwan.db.domain.auth.dto.request;

public record SignupRequest(
        String email,
        String password,
        String username
) {
}
