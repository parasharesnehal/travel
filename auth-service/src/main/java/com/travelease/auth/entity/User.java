package com.travelease.auth.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity @Table(name="users") @Data @NoArgsConstructor @AllArgsConstructor @Builder
public class User {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="user_id") private Long userId;
    private String name;
    @Column(unique = true) private String email;
    private String phone;
    @Column(name="password_hash") private String passwordHash;
    @Enumerated(EnumType.STRING) private Role role;
    @Column(name="created_at") private LocalDateTime createdAt;
    @PrePersist void pre(){ if(createdAt==null) createdAt=LocalDateTime.now(); }
}
