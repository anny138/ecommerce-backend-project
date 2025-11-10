package com.ananya.ecommerceapp.controller;
import com.ananya.ecommerceapp.dto.UserDTO;
import com.ananya.ecommerceapp.entity.User;
import com.ananya.ecommerceapp.service.UserService;
import java.util.Map;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

  private final UserService userService;

  public UserController(UserService userService) { this.userService = userService; }

  private UserDTO convertToDTO(User u) {
    UserDTO dto = new UserDTO();
    dto.setId(u.getId());
    dto.setName(u.getName());
    dto.setEmail(u.getEmail());
    dto.setRole(u.getRole());
    return dto;
  }
  @GetMapping
  public ResponseEntity<?> getAllUsers() {
      return ResponseEntity.ok(userService.findAll()
          .stream()
          .map(this::convertToDTO)
          .toList());
  }

  @PostMapping("/register")
  public ResponseEntity<?> register(@RequestBody UserDTO dto) {
    try {
      if (dto.getEmail() == null || dto.getEmail().isBlank()) {
        return ResponseEntity.badRequest().body(java.util.Map.of("error", "email is required"));
      }

      User user = new User();
      user.setName(dto.getName());
      user.setEmail(dto.getEmail());
      user.setPassword(dto.getEmail() + "123"); 
      user.setRole(dto.getRole() == null ? "CUSTOMER" : dto.getRole());
      User saved = userService.register(user);
      return ResponseEntity.ok(convertToDTO(saved));
    } catch (Exception e) {
      return ResponseEntity.badRequest().body(java.util.Map.of("error", e.getMessage()));
    }
  }

  @GetMapping("/{email}")
  public ResponseEntity<?> getUser(@PathVariable String email) {
    return userService.findByEmail(email)
            .map(u -> ResponseEntity.ok(convertToDTO(u)))
            .orElseGet(() -> ResponseEntity.notFound().build());
  }

  }



