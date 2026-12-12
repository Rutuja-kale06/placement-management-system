package com.placement.controller;

import com.placement.dto.*;
import com.placement.service.InterviewService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/interviews")
public class InterviewController {
    private final InterviewService interviewService;
    public InterviewController(InterviewService interviewService) { this.interviewService = interviewService; }

    @PostMapping
    public ResponseEntity<InterviewResponse> schedule(@Valid @RequestBody InterviewRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(interviewService.schedule(req));
    }
    @GetMapping
    public List<InterviewResponse> all() { return interviewService.findAll(); }
    @GetMapping("/{id}")
    public InterviewResponse one(@PathVariable Long id) { return interviewService.findById(id); }
    @GetMapping("/application/{applicationId}")
    public List<InterviewResponse> byApplication(@PathVariable Long applicationId) { return interviewService.findByApplication(applicationId); }
    @PutMapping("/{id}")
    public InterviewResponse update(@PathVariable Long id, @RequestBody InterviewRequest req) { return interviewService.update(id, req); }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) { interviewService.delete(id); return ResponseEntity.noContent().build(); }
}
