package com.example.userservice.dto;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.Set;

@Data
public class UserResponse {

    private Long id;
    private String username;
    private String email;
    private String firstName;
    private String lastName;
    private Set<String> roles;
    private boolean isActive;
    private boolean isBlocked;
    private LocalDateTime createdAt;
    private LocalDateTime lastLogin;
}
