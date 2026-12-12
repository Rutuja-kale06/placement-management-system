package com.placement.service;

import com.placement.dto.*;
import com.placement.entity.*;
import com.placement.exception.ResourceNotFoundException;
import com.placement.repository.*;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class JobService {
    private final JobRepository jobRepository;
    private final CompanyRepository companyRepository;

    public JobService(JobRepository jobRepository, CompanyRepository companyRepository) {
        this.jobRepository = jobRepository;
        this.companyRepository = companyRepository;
    }

    public JobResponse create(JobRequest req) {
        Company company = companyRepository.findById(req.companyId())
                .orElseThrow(() -> new ResourceNotFoundException("Company not found: " + req.companyId()));
        Job j = new Job();
        j.setCompany(company); j.setTitle(req.title()); j.setDescription(req.description());
        j.setMinCgpa(req.minCgpa()); j.setDeadline(req.deadline());
        return toResponse(jobRepository.save(j));
    }

    public List<JobResponse> findAll() { return jobRepository.findAll().stream().map(this::toResponse).toList(); }
    public JobResponse findById(Long id) { return toResponse(get(id)); }

    public JobResponse update(Long id, JobRequest req) {
        Job j = get(id);
        Company company = companyRepository.findById(req.companyId())
                .orElseThrow(() -> new ResourceNotFoundException("Company not found: " + req.companyId()));
        j.setCompany(company); j.setTitle(req.title()); j.setDescription(req.description());
        j.setMinCgpa(req.minCgpa()); j.setDeadline(req.deadline());
        return toResponse(jobRepository.save(j));
    }

    public void delete(Long id) { jobRepository.delete(get(id)); }

    private Job get(Long id) { return jobRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Job not found: " + id)); }
    private JobResponse toResponse(Job j) {
        return new JobResponse(j.getId(), j.getCompany().getId(), j.getCompany().getName(), j.getTitle(), j.getDescription(), j.getMinCgpa(), j.getDeadline(), j.getCreatedAt());
    }
}
