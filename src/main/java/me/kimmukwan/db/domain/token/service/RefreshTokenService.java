package me.kimmukwan.db.domain.token.service;


import lombok.RequiredArgsConstructor;
import me.kimmukwan.db.global.config.jwt.TokenProvider;
import me.kimmukwan.db.global.exception.CustomException;
import me.kimmukwan.db.global.exception.ExceptionMessage;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RefreshTokenService {

    private final String REFRESH_TOKEN_KEY = "refresh:";
    private final TokenProvider tokenProvider;
    private final RedisTemplate<Object, Object> redisTemplate;


    public Boolean isSaved(Long userId, String refreshToken){
        Object saveRefreshToken = redisTemplate.opsForValue().get(REFRESH_TOKEN_KEY + userId);
        if(saveRefreshToken == null){
            return false;
        }
        return saveRefreshToken.toString().equals(refreshToken);
    }

    public void save(Long userId,String refreshToken){
        if(refreshToken == null || !tokenProvider.validToken(refreshToken, TokenProvider.TYPE_REFRESH)){
            throw new CustomException(ExceptionMessage.NOT_EQUAL_REFRESHTOKEN);
        }

        redisTemplate.opsForValue().set(REFRESH_TOKEN_KEY+userId, refreshToken, TokenService.REFRESH_TOKEN_DURATION);
    }

    public void delete(Long userId){
        if(userId == null){
            return;
        }

        redisTemplate.delete(REFRESH_TOKEN_KEY+userId);
    }
}
