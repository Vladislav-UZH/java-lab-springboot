package com.example.demo.model;

import java.time.Instant;
import java.util.Map;

public class TokenRecord {
  private String token;
  private String username;
  private String appName;
  private Instant issuedAt;
  private Instant expiresAt;
  private boolean invalidated;
  private Map<String, String> metadata;

  public TokenRecord() {}
  public TokenRecord(String token, String username, String appName, Instant issuedAt, Instant expiresAt, boolean invalidated, Map<String, String> metadata) {
    this.token = token;
    this.username = username;
    this.appName = appName;
    this.issuedAt = issuedAt;
    this.expiresAt = expiresAt;
    this.invalidated = invalidated;
    this.metadata = metadata;
  }

  public String getToken() { return token; }
  public void setToken(String token) { this.token = token; }
  public String getUsername() { return username; }
  public void setUsername(String username) { this.username = username; }
  public String getAppName() { return appName; }
  public void setAppName(String appName) { this.appName = appName; }
  public Instant getIssuedAt() { return issuedAt; }
  public void setIssuedAt(Instant issuedAt) { this.issuedAt = issuedAt; }
  public Instant getExpiresAt() { return expiresAt; }
  public void setExpiresAt(Instant expiresAt) { this.expiresAt = expiresAt; }
  public boolean isInvalidated() { return invalidated; }
  public void setInvalidated(boolean invalidated) { this.invalidated = invalidated; }
  public Map<String, String> getMetadata() { return metadata; }
  public void setMetadata(Map<String, String> metadata) { this.metadata = metadata; }
}
