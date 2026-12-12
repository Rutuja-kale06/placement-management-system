package com.placement.controller;

import com.placement.dto.*;
import com.placement.service.JobService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/jobs")
public class JobController {
    private final JobService jobService;
    public JobController(JobService jobService) { this.jobService = jobService; }

    @PostMapping
    public ResponseEntity<JobResponse> create(@Valid @RequestBody JobRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(jobService.create(req));
    }
    @GetMapping
    public List<JobResponse> all() { return jobService.findAll(); }
    @GetMapping("/{id}")
    public JobResponse one(@PathVariable Long id) { return jobService.findById(id); }
    @PutMapping("/{id}")
    public JobResponse update(@PathVariable Long id, @Valid @RequestBody JobRequest req) { return jobService.update(id, req); }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) { jobService.delete(id); return ResponseEntity.noContent().build(); }
}
