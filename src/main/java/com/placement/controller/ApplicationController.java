package com.placement.controller;

import com.placement.dto.*;
import com.placement.service.ApplicationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/applications")
public class ApplicationController {
    private final ApplicationService applicationService;
    public ApplicationController(ApplicationService applicationService) { this.applicationService = applicationService; }

    @PostMapping
    public ResponseEntity<ApplicationResponse> apply(@Valid @RequestBody ApplicationRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(applicationService.apply(req));
    }
    @GetMapping
    public List<ApplicationResponse> all() { return applicationService.findAll(); }
    @GetMapping("/{id}")
    public ApplicationResponse one(@PathVariable Long id) { return applicationService.findById(id); }
    @GetMapping("/student/{studentId}")
    public List<ApplicationResponse> byStudent(@PathVariable Long studentId) { return applicationService.findByStudent(studentId); }
    @GetMapping("/job/{jobId}")
    public List<ApplicationResponse> byJob(@PathVariable Long jobId) { return applicationService.findByJob(jobId); }
    @PatchMapping("/{id}/status")
    public ApplicationResponse updateStatus(@PathVariable Long id, @RequestBody ApplicationStatusRequest req) {
        return applicationService.updateStatus(id, req.status());
    }
}
