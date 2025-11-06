package com.example.demo.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

public class RegistrationRequest {

  @NotBlank(message = "username is required")
  private String username;

  @NotBlank(message = "password is required")
  @Size(min = 6, max = 100, message = "password length must be between 6 and 100")
  private String password;

  @NotBlank(message = "email is required")
  @Email(message = "email must be valid")
  private String email;

  @NotNull(message = "birthday is required")
  @Past(message = "birthday must be in the past")
  private LocalDate birthday;

  @Pattern(regexp = "^\\+?[0-9]{10,15}$", message = "phoneNumber must be digits (10-15) and may start with +")
  private String phoneNumber;

  public String getUsername() {
    return username;
  }

  public void setUsername(String username) {
    this.username = username;
  }

  public String getPassword() {
    return password;
  }

  public void setPassword(String password) {
    this.password = password;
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
