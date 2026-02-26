package com.travelease.auth.dto;

import com.travelease.auth.entity.Role;
import jakarta.validation.constraints.*;

public class AuthDtos {
    public record ApiResponse<T>(boolean success, String message, T data, Object errors) {}
    public record RegisterRequest(@NotBlank String name, @Email @NotBlank String email, String phone, @Size(min=8) String password, @NotNull Role role) {}
    public record LoginRequest(@Email @NotBlank String email, @NotBlank String password) {}
    public record UpdateUserRequest(@NotBlank String name, String phone) {}
    public record UserResponse(Long userId, String name, String email, String phone, Role role) {}
    public record LoginResponse(String token, Long userId, String name, Role role) {}
}
