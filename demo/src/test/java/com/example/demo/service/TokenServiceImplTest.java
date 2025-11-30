package com.example.demo.service;

import com.example.demo.model.TokenRecord;
import com.example.demo.service.impl.TokenServiceImpl;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

public class TokenServiceImplTest {

  @Test
  void generateTokenContainsRequiredFields() {
    TokenServiceImpl svc = new TokenServiceImpl();
    ReflectionTestUtils.setField(svc, "appName", "demo-app");
    ReflectionTestUtils.setField(svc, "ttlMinutes", 60L);

    TokenRecord rec = svc.generate("astra", Map.of("role", "USER"));

    assertNotNull(rec.getToken());
    assertEquals("astra", rec.getUsername());
    assertEquals("demo-app", rec.getAppName());
    assertNotNull(rec.getIssuedAt());
    assertNotNull(rec.getExpiresAt());
    assertTrue(rec.getExpiresAt().isAfter(rec.getIssuedAt()));
    assertFalse(rec.isInvalidated());
  }

  @Test
  void validateThenInvalidate() {
    TokenServiceImpl svc = new TokenServiceImpl();
    ReflectionTestUtils.setField(svc, "appName", "demo-app");
    ReflectionTestUtils.setField(svc, "ttlMinutes", 1L);

    TokenRecord rec = svc.generate("astra", Map.of());
    TokenRecord ok = svc.validate(rec.getToken());
    assertEquals(rec.getToken(), ok.getToken());

    svc.invalidate(rec.getToken());
    assertThrows(RuntimeException.class, () -> svc.validate(rec.getToken()));
  }
}
