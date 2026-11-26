package me.kimmukwan.db.domain.token.service;

import lombok.RequiredArgsConstructor;
import me.kimmukwan.db.domain.user.entity.User;
import me.kimmukwan.db.domain.user.repository.UserRepository;
import me.kimmukwan.db.global.config.jwt.TokenProvider;
import me.kimmukwan.db.global.exception.CustomException;
import me.kimmukwan.db.global.exception.ExceptionMessage;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
@RequiredArgsConstructor
public class TokenService {
    public static final Duration ACCESS_TOKEN_DURATION = Duration.ofHours(2);

    public static final String REFRESH_TOKEN_COOKIE_NAME = "refresh_token";
    public static final Duration REFRESH_TOKEN_DURATION = Duration.ofDays(14);
    private final TokenProvider tokenProvider;
    private final RefreshTokenService refreshTokenService;
    private final UserRepository userRepository;

    public String createNewAccessToken(String refreshToken){
        if(refreshToken == null || !tokenProvider.validToken(refreshToken, TokenProvider.TYPE_REFRESH)){
            throw new CustomException(ExceptionMessage.NOT_EQUAL_REFRESHTOKEN);
        }

        Long userId = tokenProvider.getUserId(refreshToken);
        if(!refreshTokenService.isSaved(userId, refreshToken)){
            throw new CustomException(ExceptionMessage.NOT_EQUAL_REFRESHTOKEN);
        }

        User user = userRepository.findById(userId).orElseThrow(() -> new CustomException(ExceptionMessage.NOT_FOUND_USER));

        return tokenProvider.generateToken(user, TokenService.ACCESS_TOKEN_DURATION, TokenProvider.TYPE_ACCESS);
    }

    public void logout(String refreshToken, Long userId){
        if(userId == null && refreshToken != null && tokenProvider.validToken(refreshToken, TokenProvider.TYPE_REFRESH)){
            userId = tokenProvider.getUserId(refreshToken);
        }
        refreshTokenService.delete(userId);
    }
}
