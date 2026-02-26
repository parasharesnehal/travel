package com.travelease.auth.service;

import com.travelease.auth.dto.AuthDtos.*;
import java.util.List;

public interface AuthService {
    UserResponse register(RegisterRequest request);
    LoginResponse login(LoginRequest request);
    UserResponse getUser(Long id, String callerId, String role);
    UserResponse updateUser(Long id, UpdateUserRequest request, String callerId, String role);
    List<UserResponse> getAll(String role);
    void delete(Long id, String role);
}
