package com.vtuber.wafuseph_backend.DTO;

import java.time.Instant;

public record ContactResponse(
    Long id,
    String email,
    String senderName,
    String message,
    Instant createdAt
) {}