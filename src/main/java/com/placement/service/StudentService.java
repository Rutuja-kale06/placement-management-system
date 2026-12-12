package com.placement.service;

import com.placement.dto.*;
import com.placement.entity.*;
import com.placement.exception.ResourceNotFoundException;
import com.placement.repository.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class StudentService {
    private final StudentRepository studentRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public StudentService(StudentRepository studentRepository, UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.studentRepository = studentRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public StudentResponse create(StudentRequest req) {
        User user = userRepository.findByEmail(req.email()).orElse(null);
        if (user == null) {
            user = new User();
            user.setName(req.name());
            user.setEmail(req.email());
            user.setPassword(passwordEncoder.encode(req.password()));
            user.setRole(Role.STUDENT);
            user = userRepository.save(user);
        } else {
            // allow creating profile for an already-registered STUDENT user
            if (user.getRole() != Role.STUDENT) throw new IllegalArgumentException("Email already registered with a different role");
            if (studentRepository.findByUserId(user.getId()).isPresent()) throw new IllegalArgumentException("Student profile already exists for this email");
            user.setName(req.name());
            if (req.password() != null && !req.password().isBlank()) user.setPassword(passwordEncoder.encode(req.password()));
            user = userRepository.save(user);
        }

        Student s = new Student();
        s.setUser(user);
        s.setBranch(req.branch());
        s.setCgpa(req.cgpa());
        s.setGraduationYear(req.graduationYear());
        s.setResumeUrl(req.resumeUrl());
        s = studentRepository.save(s);
        return toResponse(s);
    }

    public List<StudentResponse> findAll() {
        return studentRepository.findAll().stream().map(this::toResponse).toList();
    }

    public StudentResponse findById(Long id) {
        return toResponse(get(id));
    }

    @Transactional
    public StudentResponse update(Long id, StudentRequest req) {
        Student s = get(id);
        User u = s.getUser();
        u.setName(req.name());
        u.setEmail(req.email());
        if (req.password() != null && !req.password().isBlank()) u.setPassword(passwordEncoder.encode(req.password()));
        userRepository.save(u);
        s.setBranch(req.branch());
        s.setCgpa(req.cgpa());
        s.setGraduationYear(req.graduationYear());
        s.setResumeUrl(req.resumeUrl());
        return toResponse(studentRepository.save(s));
    }

    @Transactional
    public void delete(Long id) {
        Student s = get(id);
        studentRepository.delete(s);
        userRepository.delete(s.getUser());
    }

    private Student get(Long id) {
        return studentRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Student not found: " + id));
    }

    private StudentResponse toResponse(Student s) {
        User u = s.getUser();
        return new StudentResponse(s.getId(), u.getId(), u.getName(), u.getEmail(), s.getBranch(), s.getCgpa(), s.getGraduationYear(), s.getResumeUrl(), u.getCreatedAt());
    }
}
