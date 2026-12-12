package com.placement.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

public record JobRequest(
        @NotNull Long companyId,
        @NotBlank String title,
        String description,
        @DecimalMin("0.0") @DecimalMax("10.0") BigDecimal minCgpa,
        LocalDate deadline
) {}
