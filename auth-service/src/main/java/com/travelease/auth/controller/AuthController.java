package com.travelease.auth.controller;

import com.travelease.auth.dto.AuthDtos.*;
import com.travelease.auth.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j @RestController @RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;
    @PostMapping("/register") public ResponseEntity<ApiResponse<UserResponse>> register(@Valid @RequestBody RegisterRequest req){ return ResponseEntity.ok(new ApiResponse<>(true,"Operation successful",authService.register(req),null)); }
    @PostMapping("/login") public ResponseEntity<ApiResponse<LoginResponse>> login(@Valid @RequestBody LoginRequest req){ return ResponseEntity.ok(new ApiResponse<>(true,"Operation successful",authService.login(req),null)); }
    @GetMapping("/users/{id}") public ResponseEntity<ApiResponse<UserResponse>> get(@PathVariable Long id,@RequestHeader(value="X-User-Id",required=false) String userId,@RequestHeader(value="X-User-Role",required=false) String role){return ResponseEntity.ok(new ApiResponse<>(true,"Operation successful",authService.getUser(id,userId,role),null));}
    @PutMapping("/users/{id}") public ResponseEntity<ApiResponse<UserResponse>> update(@PathVariable Long id,@Valid @RequestBody UpdateUserRequest req,@RequestHeader(value="X-User-Id",required=false) String userId,@RequestHeader(value="X-User-Role",required=false) String role){return ResponseEntity.ok(new ApiResponse<>(true,"Operation successful",authService.updateUser(id,req,userId,role),null));}
    @GetMapping("/users") public ResponseEntity<ApiResponse<List<UserResponse>>> all(@RequestHeader(value="X-User-Role",required=false) String role){return ResponseEntity.ok(new ApiResponse<>(true,"Operation successful",authService.getAll(role),null));}
    @DeleteMapping("/users/{id}") public ResponseEntity<ApiResponse<String>> del(@PathVariable Long id,@RequestHeader(value="X-User-Role",required=false) String role){authService.delete(id,role);return ResponseEntity.ok(new ApiResponse<>(true,"Operation successful","deleted",null));}
}
