package com.placement.dto;
import java.time.LocalDateTime;
public record ApplicationResponse(
        Long id, Long studentId, String studentName, Long jobId, String jobTitle, String status, LocalDateTime appliedAt
) {}
