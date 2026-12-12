package com.placement.service;

import com.placement.dto.*;
import com.placement.entity.*;
import com.placement.exception.ResourceNotFoundException;
import com.placement.repository.*;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class InterviewService {
    private final InterviewRepository interviewRepository;
    private final ApplicationRepository applicationRepository;

    public InterviewService(InterviewRepository interviewRepository, ApplicationRepository applicationRepository) {
        this.interviewRepository = interviewRepository;
        this.applicationRepository = applicationRepository;
    }

    public InterviewResponse schedule(InterviewRequest req) {
        Application app = applicationRepository.findById(req.applicationId())
                .orElseThrow(() -> new ResourceNotFoundException("Application not found: " + req.applicationId()));
        Interview i = new Interview();
        i.setApplication(app);
        i.setInterviewDate(req.interviewDate());
        i.setResult(req.result() == null ? "SCHEDULED" : req.result());
        return toResponse(interviewRepository.save(i));
    }

    public List<InterviewResponse> findAll() { return interviewRepository.findAll().stream().map(this::toResponse).toList(); }
    public InterviewResponse findById(Long id) { return toResponse(get(id)); }
    public List<InterviewResponse> findByApplication(Long applicationId) { return interviewRepository.findByApplicationId(applicationId).stream().map(this::toResponse).toList(); }

    public InterviewResponse update(Long id, InterviewRequest req) {
        Interview i = get(id);
        if (req.applicationId() != null && !req.applicationId().equals(i.getApplication().getId())) {
            Application app = applicationRepository.findById(req.applicationId())
                    .orElseThrow(() -> new ResourceNotFoundException("Application not found: " + req.applicationId()));
            i.setApplication(app);
        }
        if (req.interviewDate() != null) i.setInterviewDate(req.interviewDate());
        if (req.result() != null) i.setResult(req.result());
        return toResponse(interviewRepository.save(i));
    }

    public void delete(Long id) { interviewRepository.delete(get(id)); }

    private Interview get(Long id) { return interviewRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Interview not found: " + id)); }
    private InterviewResponse toResponse(Interview i) {
        Application a = i.getApplication();
        return new InterviewResponse(i.getId(), a.getId(), a.getStudent().getUser().getName(), a.getJob().getTitle(), i.getInterviewDate(), i.getResult());
    }
}
