package com.placement.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record JobResponse(
        Long id, Long companyId, String companyName,
        String title, String description, BigDecimal minCgpa, LocalDate deadline, LocalDateTime createdAt
) {}
