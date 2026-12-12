package com.placement.dto;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

public record InterviewRequest(
        @NotNull Long applicationId,
        @NotNull LocalDateTime interviewDate,
        String result
) {}
