package me.kimmukwan.db.domain.auth.service;

import lombok.RequiredArgsConstructor;
import me.kimmukwan.db.domain.auth.dto.request.LoginRequest;
import me.kimmukwan.db.domain.auth.dto.request.SignupRequest;
import me.kimmukwan.db.domain.auth.dto.response.loginResponse.LoginResponse;
import me.kimmukwan.db.domain.token.service.TokenService;
import me.kimmukwan.db.domain.user.entity.User;
import me.kimmukwan.db.domain.user.repository.UserRepository;
import me.kimmukwan.db.global.config.jwt.TokenProvider;
import me.kimmukwan.db.global.exception.CustomException;
import me.kimmukwan.db.global.exception.ExceptionMessage;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthService {


    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final TokenProvider tokenProvider;
    private final RedisTemplate<Object, Object> redisTemplate;

    private final static String REFRESH_KEY = "refresh:";

    public void signup(SignupRequest request){
        if (request.email() == null ||
        request.password() == null||
        request.username() == null){
            throw new CustomException(ExceptionMessage.NOT_INFO);
        }

        Optional<User> user = userRepository.findByUsername(request.username());

        if(user.isPresent()){
            throw new CustomException(ExceptionMessage.EQUAL_USER);
        }


        String password = passwordEncoder.encode(request.password());

        User user1 = User.builder()
                .email(request.email()).username(request.username()).password(password).build();
        userRepository.save(user1);
    }

    public LoginResponse login(LoginRequest request){
        if(request.username().isEmpty() || request.password().isEmpty()){
            throw new CustomException(ExceptionMessage.NOT_INFO);
        }

        Optional<User> user = userRepository.findByUsername(request.username());

        if(user.isEmpty()){
            throw new CustomException(ExceptionMessage.NOT_FOUND_USER);
        }

        if(!passwordEncoder.matches(request.password(), user.get().getPassword())){
            throw new CustomException(ExceptionMessage.NOT_EQUAL_PASSWORD);
        }

        String accessToken = tokenProvider.generateToken(user.get(), TokenService.ACCESS_TOKEN_DURATION, TokenProvider.TYPE_ACCESS);
        String refreshToken = tokenProvider.generateToken(user.get(), TokenService.REFRESH_TOKEN_DURATION, TokenProvider.TYPE_REFRESH);
        redisTemplate.opsForValue().set(REFRESH_KEY + user.get().getId(), refreshToken, TokenService.REFRESH_TOKEN_DURATION);

        return LoginResponse.from(accessToken, refreshToken);
    }
}
