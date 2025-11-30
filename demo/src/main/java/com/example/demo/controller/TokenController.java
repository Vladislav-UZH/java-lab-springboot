package com.example.demo.controller;

import com.example.demo.dto.AuthResponse;
import com.example.demo.model.TokenRecord;
import com.example.demo.security.TokenRequired;
import com.example.demo.service.TokenService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/token")
public class TokenController {
  private final TokenService tokenService;

  public TokenController(TokenService tokenService) {
    this.tokenService = tokenService;
  }

  @PostMapping("/refresh")
  @TokenRequired
  public AuthResponse refresh(HttpServletRequest request) {
    String auth = request.getHeader("Authorization");
    String token = auth.substring(7);
    TokenRecord rec = tokenService.refresh(token);
    return new AuthResponse("Токен оновлено", rec.getToken(), rec.getExpiresAt());
  }

  @PostMapping("/invalidate")
  @TokenRequired
  public AuthResponse invalidate(HttpServletRequest request) {
    String auth = request.getHeader("Authorization");
    String token = auth.substring(7);
    tokenService.invalidate(token);
    return new AuthResponse("Токен інвалідовано", null, null);
  }
}
