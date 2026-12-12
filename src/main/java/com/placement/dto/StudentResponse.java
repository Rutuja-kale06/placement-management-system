package com.placement.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record StudentResponse(
        Long id, Long userId, String name, String email,
        String branch, BigDecimal cgpa, Integer graduationYear, String resumeUrl,
        LocalDateTime createdAt
) {}
