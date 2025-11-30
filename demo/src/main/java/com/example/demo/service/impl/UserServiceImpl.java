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
      log.warn("Спроба реєстрації існуючого користувача: {}", username);
      throw new UserAlreadyExistsException("Користувач із таким username вже існує");
    }
    User user = new User(username, request.getPassword(), request.getEmail(), request.getBirthday(), request.getPhoneNumber());
    users.put(username, user);
    log.info("Користувач зареєстрований: {}", username);
  }

  @Override
  public void login(LoginRequest request) {
    String username = request.getUsername().trim().toLowerCase();
    User user = users.get(username);
    if (user == null) {
      log.warn("Невдала авторизація: користувач не знайдений {}", username);
      throw new InvalidCredentialsException("Невірний username або пароль");
    }
    if (!user.getPasswordHash().equals(request.getPassword())) {
      log.warn("Невдала авторизація: неправильний пароль для {}", username);
      throw new InvalidCredentialsException("Невірний username або пароль");
    }
    log.info("Користувач успішно авторизований: {}", username);
  }
}
