package com.placement.service;

import com.placement.dto.*;
import com.placement.repository.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class ApplicationServiceTest {

    @Autowired ApplicationService applicationService;
    @Autowired StudentService studentService;
    @Autowired CompanyService companyService;
    @Autowired JobService jobService;

    private StudentResponse createStudent(String email, BigDecimal cgpa) {
        return studentService.create(new StudentRequest("Stu", email, "pass123", "CSE", cgpa, 2026, "http://r"));
    }

    private JobResponse createJob(BigDecimal minCgpa, LocalDate deadline) {
        CompanyResponse c = companyService.create(new CompanyRequest("Acme", "Pune", "https://acme.test"));
        return jobService.create(new JobRequest(c.id(), "SDE", "desc", minCgpa, deadline));
    }

    @Test
    void apply_success() {
        StudentResponse s = createStudent("a@test.com", new BigDecimal("8.50"));
        JobResponse j = createJob(new BigDecimal("7.00"), LocalDate.now().plusDays(10));
        ApplicationResponse r = applicationService.apply(new ApplicationRequest(s.id(), j.id()));
        assertEquals("APPLIED", r.status());
        assertEquals(s.id(), r.studentId());
    }

    @Test
    void apply_rejectsDuplicate() {
        StudentResponse s = createStudent("b@test.com", new BigDecimal("8.00"));
        JobResponse j = createJob(new BigDecimal("7.00"), LocalDate.now().plusDays(10));
        applicationService.apply(new ApplicationRequest(s.id(), j.id()));
        assertThrows(IllegalArgumentException.class, () -> applicationService.apply(new ApplicationRequest(s.id(), j.id())));
    }

    @Test
    void apply_rejectsLowCgpa() {
        StudentResponse s = createStudent("c@test.com", new BigDecimal("6.00"));
        JobResponse j = createJob(new BigDecimal("7.00"), LocalDate.now().plusDays(10));
        assertThrows(IllegalArgumentException.class, () -> applicationService.apply(new ApplicationRequest(s.id(), j.id())));
    }

    @Test
    void apply_rejectsPastDeadline() {
        StudentResponse s = createStudent("d@test.com", new BigDecimal("9.00"));
        JobResponse j = createJob(new BigDecimal("7.00"), LocalDate.now().minusDays(1));
        assertThrows(IllegalArgumentException.class, () -> applicationService.apply(new ApplicationRequest(s.id(), j.id())));
    }
}
