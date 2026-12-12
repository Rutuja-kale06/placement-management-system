package com.placement.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record StudentRequest(
        @NotBlank String name,
        @Email @NotBlank String email,
        @NotBlank String password,
        String branch,
        @DecimalMin("0.0") @DecimalMax("10.0") BigDecimal cgpa,
        Integer graduationYear,
        String resumeUrl
) {}
