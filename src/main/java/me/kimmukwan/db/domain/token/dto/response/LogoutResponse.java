package me.kimmukwan.db.domain.token.dto.response;

import me.kimmukwan.db.domain.auth.dto.response.loginResponse.LoginResponse;
import org.springframework.http.ResponseCookie;

public record LogoutResponse(
        ResponseCookie cookie,
        String message
) {

    public static LogoutResponse from(ResponseCookie cookie,
                                      String message){
        return new LogoutResponse(cookie, message);
    }
}
