package com.example.demo.service;

import com.example.demo.dto.LoginRequest;
import com.example.demo.dto.RegistrationRequest;

public interface UserService {
  void register(RegistrationRequest request);
  void login(LoginRequest request);
}
