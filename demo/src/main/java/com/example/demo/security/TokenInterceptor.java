package com.example.demo.security;

import com.example.demo.model.TokenRecord;
import com.example.demo.service.TokenService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

public class TokenInterceptor implements HandlerInterceptor {
  private final TokenService tokenService;

  public TokenInterceptor(TokenService tokenService) {
    this.tokenService = tokenService;
  }

  @Override
  public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
    if (!(handler instanceof HandlerMethod hm)) return true;
    boolean required = hm.getMethod().isAnnotationPresent(TokenRequired.class)
        || hm.getBeanType().isAnnotationPresent(TokenRequired.class);
    if (!required) return true;
    String auth = request.getHeader("Authorization");
    if (auth == null || !auth.startsWith("Bearer ")) throw new RuntimeException("Відсутній токен");
    String token = auth.substring(7);
    TokenRecord rec = tokenService.validate(token);
    request.setAttribute("user.username", rec.getUsername());
    if (rec.getMetadata() != null) rec.getMetadata().forEach(request::setAttribute);
    return true;
  }
}
