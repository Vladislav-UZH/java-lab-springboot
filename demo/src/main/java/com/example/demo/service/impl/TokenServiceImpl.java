package com.example.demo.service.impl;

import com.example.demo.exception.TokenExpiredException;
import com.example.demo.exception.TokenInvalidException;
import com.example.demo.model.TokenRecord;
import com.example.demo.service.TokenService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.security.SecureRandom;
import java.time.Duration;
import java.time.Instant;
import java.util.Base64;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class TokenServiceImpl implements TokenService {
  private static final Logger log = LoggerFactory.getLogger(TokenServiceImpl.class);
  private final Map<String, TokenRecord> store = new ConcurrentHashMap<>();
  private final SecureRandom random = new SecureRandom();

  @Value("${spring.application.name:app}")
  private String appName;
  @Value("${token.ttl.minutes:60}")
  private long ttlMinutes;

  @Override
  public TokenRecord generate(String username, Map<String, String> metadata) {
    byte[] bytes = new byte[32];
    random.nextBytes(bytes);
    String token = Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
    Instant now = Instant.now();
    Instant exp = now.plus(Duration.ofMinutes(ttlMinutes));
    TokenRecord rec = new TokenRecord(token, username, appName, now, exp, false, metadata);
    store.put(token, rec);
    log.info("Згенеровано токен для користувача: {}", username);
    return rec;
  }

  @Override
  public TokenRecord validate(String token) {
    TokenRecord rec = store.get(token);
    if (rec == null || rec.isInvalidated()) {
      log.warn("Недійсний токен");
      throw new TokenInvalidException("Токен недійсний");
    }
    if (Instant.now().isAfter(rec.getExpiresAt())) {
      log.warn("Прострочений токен для користувача: {}", rec.getUsername());
      throw new TokenExpiredException("Токен прострочений");
    }
    return rec;
  }

  @Override
  public void invalidate(String token) {
    TokenRecord rec = store.get(token);
    if (rec == null) throw new TokenInvalidException("Токен недійсний");
    rec.setInvalidated(true);
    log.info("Токен інвалідовано для користувача: {}", rec.getUsername());
  }

  @Override
  public TokenRecord refresh(String token) {
    TokenRecord old = validate(token);
    invalidate(token);
    return generate(old.getUsername(), old.getMetadata());
  }
}
