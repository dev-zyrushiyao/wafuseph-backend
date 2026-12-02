package com.vtuber.wafuseph_backend.DTO;

import java.util.UUID;

public record LoginResponse(
    UUID id,
    String token,
    String tokenType,
    String email,
    String name,
    String role
) {}