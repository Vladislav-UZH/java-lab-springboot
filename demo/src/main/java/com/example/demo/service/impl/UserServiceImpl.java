package com.example.demo.service.impl;

import com.example.demo.dto.LoginRequest;
import com.example.demo.dto.RegistrationRequest;
import com.example.demo.exception.InvalidCredentialsException;
import com.example.demo.exception.UserAlreadyExistsException;
import com.example.demo.model.User;
import com.example.demo.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

@Service
public class UserServiceImpl implements UserService {

  private static final Logger log = LoggerFactory.getLogger(UserServiceImpl.class);

  private final Map<String, User> users = new ConcurrentHashMap<>();

  @Override
  public void register(RegistrationRequest request) {
    String username = request.getUsername().trim().toLowerCase();

    if (users.containsKey(username)) {
      log.warn("Register attempt for existing username: {}", username);
      throw new UserAlreadyExistsException("User with this username already exists");
    }

    User user = new User(
        username,
        request.getPassword(),
        request.getEmail(),
        request.getBirthday(),
        request.getPhoneNumber()
    );

    users.put(username, user);
    log.info("User registered: {}", username);
  }

  @Override
  public void login(LoginRequest request) {
    String username = request.getUsername().trim().toLowerCase();

    User user = users.get(username);
    if (user == null) {
      log.warn("Login failed: user not found: {}", username);
      throw new InvalidCredentialsException("Invalid username or password");
    }

    if (!user.getPasswordHash().equals(request.getPassword())) {
      log.warn("Login failed: bad password for {}", username);
      throw new InvalidCredentialsException("Invalid username or password");
    }

    log.info("User logged in: {}", username);
  }
}
