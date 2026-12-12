package com.placement.dto;
import jakarta.validation.constraints.NotNull;
public record ApplicationRequest(@NotNull Long studentId, @NotNull Long jobId) {}
