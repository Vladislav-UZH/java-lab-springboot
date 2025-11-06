package com.example.demo.model;

import java.time.LocalDate;

public class User {
  private String username;
  private String passwordHash;
  private String email;
  private LocalDate birthday;
  private String phoneNumber;

  public User() {
  }

  public User(String username, String passwordHash, String email, LocalDate birthday, String phoneNumber) {
    this.username = username;
    this.passwordHash = passwordHash;
    this.email = email;
    this.birthday = birthday;
    this.phoneNumber = phoneNumber;
  }

  public String getUsername() {
    return username;
  }

  public void setUsername(String username) {
    this.username = username;
  }

  public String getPasswordHash() {
    return passwordHash;
  }

  public void setPasswordHash(String passwordHash) {
    this.passwordHash = passwordHash;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public LocalDate getBirthday() {
    return birthday;
  }

  public void setBirthday(LocalDate birthday) {
    this.birthday = birthday;
  }

  public String getPhoneNumber() {
    return phoneNumber;
  }

  public void setPhoneNumber(String phoneNumber) {
    this.phoneNumber = phoneNumber;
  }
}
