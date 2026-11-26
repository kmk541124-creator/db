package me.kimmukwan.db.domain.auth.controller;

import lombok.RequiredArgsConstructor;
import me.kimmukwan.db.domain.auth.dto.request.LoginRequest;
import me.kimmukwan.db.domain.auth.dto.request.SignupRequest;
import me.kimmukwan.db.domain.auth.dto.response.loginResponse.LoginResponse;
import me.kimmukwan.db.domain.auth.service.AuthService;
import me.kimmukwan.db.global.ApiResponse;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {


    private final AuthService authService;

    @PostMapping("/signup")
    public ApiResponse<Void> signup(@RequestBody SignupRequest request){
        authService.signup(request);

        return ApiResponse.response(201, true, null ,null);
    }

    @GetMapping("/login")
    public ApiResponse<LoginResponse> login(@RequestBody LoginRequest request){
        LoginResponse loginResponse = authService.login(request);

        return ApiResponse.response(200, true, loginResponse, null);
    }
}
