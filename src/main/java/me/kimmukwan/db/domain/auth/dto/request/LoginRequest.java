package me.kimmukwan.db.domain.auth.dto.request;

public record LoginRequest(
        String username,
        String password
) {
}
