package com.example.demo.dto;

import java.time.Instant;

public class AuthResponse {
  private String message;
  private String token;
  private Instant expiresAt;

  public AuthResponse() {}
  public AuthResponse(String message, String token, Instant expiresAt) {
    this.message = message;
    this.token = token;
    this.expiresAt = expiresAt;
  }

  public String getMessage() { return message; }
  public void setMessage(String message) { this.message = message; }
  public String getToken() { return token; }
  public void setToken(String token) { this.token = token; }
  public Instant getExpiresAt() { return expiresAt; }
  public void setExpiresAt(Instant expiresAt) { this.expiresAt = expiresAt; }
}
