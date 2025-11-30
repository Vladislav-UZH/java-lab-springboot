package com.example.demo.service;

import com.example.demo.model.TokenRecord;
import java.util.Map;

public interface TokenService {
  TokenRecord generate(String username, Map<String, String> metadata);
  TokenRecord validate(String token);
  void invalidate(String token);
  TokenRecord refresh(String token);
}
