package com.travelease.auth.service.impl;

import com.travelease.auth.dto.AuthDtos.*;
import com.travelease.auth.entity.Role;
import com.travelease.auth.entity.User;
import com.travelease.auth.exception.CustomExceptions.*;
import com.travelease.auth.repository.UserRepository;
import com.travelease.auth.service.AuthService;
import com.travelease.auth.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j @Service @RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final UserRepository repo; private final PasswordEncoder encoder; private final JwtUtil jwtUtil;
    @Override public UserResponse register(RegisterRequest req) {
        if(repo.existsByEmail(req.email())) throw new BadRequestException("Email already exists");
        User saved = repo.save(User.builder().name(req.name()).email(req.email()).phone(req.phone()).passwordHash(encoder.encode(req.password())).role(req.role()).build());
        log.info("Registered user {}", saved.getEmail()); return map(saved);
    }
    @Override public LoginResponse login(LoginRequest req) {
        User user = repo.findByEmail(req.email()).orElseThrow(() -> new BadRequestException("Invalid credentials"));
        if(!encoder.matches(req.password(), user.getPasswordHash())) throw new BadRequestException("Invalid credentials");
        return new LoginResponse(jwtUtil.generateToken(user), user.getUserId(), user.getName(), user.getRole());
    }
    @Override public UserResponse getUser(Long id, String callerId, String role) { if(!isAdmin(role)&&!id.toString().equals(callerId)) throw new UnauthorizedException("Forbidden"); return map(get(id)); }
    @Override public UserResponse updateUser(Long id, UpdateUserRequest request, String callerId, String role) {
        if(!isAdmin(role)&&!id.toString().equals(callerId)) throw new UnauthorizedException("Forbidden");
        User u=get(id); u.setName(request.name()); u.setPhone(request.phone()); return map(repo.save(u));
    }
    @Override public List<UserResponse> getAll(String role) { if(!isAdmin(role)) throw new UnauthorizedException("Admin only"); return repo.findAll().stream().map(this::map).toList(); }
    @Override public void delete(Long id, String role) { if(!isAdmin(role)) throw new UnauthorizedException("Admin only"); repo.deleteById(id); }
    private User get(Long id){ return repo.findById(id).orElseThrow(()->new NotFoundException("User not found")); }
    private boolean isAdmin(String r){ return Role.Admin.name().equals(r); }
    private UserResponse map(User u){ return new UserResponse(u.getUserId(),u.getName(),u.getEmail(),u.getPhone(),u.getRole()); }
}
