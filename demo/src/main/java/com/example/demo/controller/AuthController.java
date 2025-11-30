package com.example.demo.controller;

import com.example.demo.dto.AuthResponse;
import com.example.demo.dto.LoginRequest;
import com.example.demo.dto.RegistrationRequest;
import com.example.demo.model.TokenRecord;
import com.example.demo.service.TokenService;
import com.example.demo.service.UserService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
  private static final Logger log = LoggerFactory.getLogger(AuthController.class);
  private final UserService userService;
  private final TokenService tokenService;

  public AuthController(UserService userService, TokenService tokenService) {
    this.userService = userService;
    this.tokenService = tokenService;
  }

  @PostMapping("/register")
  public AuthResponse register(@Valid @RequestBody RegistrationRequest request) {
    userService.register(request);
    Map<String,String> meta = Map.of("user.email", request.getEmail());
    TokenRecord rec = tokenService.generate(request.getUsername().trim().toLowerCase(), meta);
    log.info("Видано токен після реєстрації для {}", request.getUsername());
    return new AuthResponse("Реєстрація успішна", rec.getToken(), rec.getExpiresAt());
  }

  @PostMapping("/login")
  public AuthResponse login(@Valid @RequestBody LoginRequest request) {
    userService.login(request);
    Map<String,String> meta = Map.of();
    TokenRecord rec = tokenService.generate(request.getUsername().trim().toLowerCase(), meta);
    log.info("Видано токен після авторизації для {}", request.getUsername());
    return new AuthResponse("Вхід успішний", rec.getToken(), rec.getExpiresAt());
  }
}
