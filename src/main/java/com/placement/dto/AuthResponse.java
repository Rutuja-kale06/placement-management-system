package com.placement.dto;

import com.placement.entity.Role;

public record AuthResponse(Long userId, String name, String email, Role role, String message) {}
