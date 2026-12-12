package com.placement.dto;
import java.time.LocalDateTime;
public record InterviewResponse(Long id, Long applicationId, String studentName, String jobTitle, LocalDateTime interviewDate, String result) {}
