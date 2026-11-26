package me.kimmukwan.db.domain.token.controller;


import lombok.RequiredArgsConstructor;
import me.kimmukwan.db.domain.token.dto.request.CreateTokenRequest;
import me.kimmukwan.db.domain.token.dto.response.CreateTokenResponse;
import me.kimmukwan.db.domain.token.dto.response.LogoutResponse;
import me.kimmukwan.db.domain.token.service.TokenService;
import me.kimmukwan.db.domain.user.entity.User;
import me.kimmukwan.db.global.ApiResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseCookie;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/api/token")
@RequiredArgsConstructor
public class TokenApiController {

    private final TokenService tokenService;

    @Value("${cookie.refresh-token.secure}")
    private boolean cookieSecure;

    @Value("${cookie.refresh-token.same-site}")
    private String cookieSameSite;

    @GetMapping
    public ApiResponse<CreateTokenResponse> createToken(
            @CookieValue(value = TokenService.REFRESH_TOKEN_COOKIE_NAME, required = false) String cookieToken,
            @RequestBody CreateTokenRequest request
            ){

        String refreshToken = cookieToken != null ? cookieToken : (request != null ? request.refreshToken() : null);
        String accessToken = tokenService.createNewAccessToken(refreshToken);
        CreateTokenResponse createTokenResponse = CreateTokenResponse.from(accessToken);

        return ApiResponse.response(200, true, createTokenResponse, null);
    }

    @GetMapping("/logout")
    public ApiResponse<LogoutResponse> logout(
            @CookieValue(value = TokenService.REFRESH_TOKEN_COOKIE_NAME, required = false) String cookieToken,
            @AuthenticationPrincipal User user
    ){
        tokenService.logout(cookieToken, user != null ? user.getId() : null);

        ResponseCookie cookie = ResponseCookie.from(TokenService.REFRESH_TOKEN_COOKIE_NAME, "")
                .path("/")
                .maxAge(0)
                .httpOnly(true)
                .secure(cookieSecure)
                .sameSite(cookieSameSite)
                .build();

        LogoutResponse logoutResponse = LogoutResponse.from(cookie, "로그아웃했습니다");
        return ApiResponse.response(200, true, logoutResponse, null);
    }
}
