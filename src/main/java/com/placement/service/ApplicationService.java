package com.placement.service;

import com.placement.dto.*;
import com.placement.entity.*;
import com.placement.exception.ResourceNotFoundException;
import com.placement.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.List;

@Service
public class ApplicationService {
    private final ApplicationRepository applicationRepository;
    private final StudentRepository studentRepository;
    private final JobRepository jobRepository;

    public ApplicationService(ApplicationRepository applicationRepository, StudentRepository studentRepository, JobRepository jobRepository) {
        this.applicationRepository = applicationRepository;
        this.studentRepository = studentRepository;
        this.jobRepository = jobRepository;
    }

    @Transactional
    public ApplicationResponse apply(ApplicationRequest req) {
        if (applicationRepository.existsByStudentIdAndJobId(req.studentId(), req.jobId())) {
            throw new IllegalArgumentException("Student already applied for this job");
        }
        Student student = studentRepository.findById(req.studentId())
                .orElseThrow(() -> new ResourceNotFoundException("Student not found: " + req.studentId()));
        Job job = jobRepository.findById(req.jobId())
                .orElseThrow(() -> new ResourceNotFoundException("Job not found: " + req.jobId()));

        if (job.getDeadline() != null && job.getDeadline().isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Application deadline has passed for this job");
        }
        if (job.getMinCgpa() != null && student.getCgpa() != null && student.getCgpa().compareTo(job.getMinCgpa()) < 0) {
            throw new IllegalArgumentException("Student CGPA does not meet minimum requirement: " + job.getMinCgpa());
        }
        if (job.getMinCgpa() != null && student.getCgpa() == null) {
            throw new IllegalArgumentException("Student CGPA is required to apply for this job");
        }

        Application a = new Application();
        a.setStudent(student);
        a.setJob(job);
        a.setStatus("APPLIED");
        return toResponse(applicationRepository.save(a));
    }

    public List<ApplicationResponse> findAll() { return applicationRepository.findAll().stream().map(this::toResponse).toList(); }
    public ApplicationResponse findById(Long id) { return toResponse(get(id)); }
    public List<ApplicationResponse> findByStudent(Long studentId) { return applicationRepository.findByStudentId(studentId).stream().map(this::toResponse).toList(); }
    public List<ApplicationResponse> findByJob(Long jobId) { return applicationRepository.findByJobId(jobId).stream().map(this::toResponse).toList(); }

    @Transactional
    public ApplicationResponse updateStatus(Long id, String status) {
        Application a = get(id);
        a.setStatus(status);
        return toResponse(applicationRepository.save(a));
    }

    private Application get(Long id) { return applicationRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Application not found: " + id)); }
    private ApplicationResponse toResponse(Application a) {
        return new ApplicationResponse(a.getId(), a.getStudent().getId(), a.getStudent().getUser().getName(),
                a.getJob().getId(), a.getJob().getTitle(), a.getStatus(), a.getAppliedAt());
    }
}
