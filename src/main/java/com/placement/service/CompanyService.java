package com.placement.service;

import com.placement.dto.*;
import com.placement.entity.Company;
import com.placement.exception.ResourceNotFoundException;
import com.placement.repository.CompanyRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CompanyService {
    private final CompanyRepository companyRepository;
    public CompanyService(CompanyRepository companyRepository) { this.companyRepository = companyRepository; }

    public CompanyResponse create(CompanyRequest req) {
        Company c = new Company();
        c.setName(req.name()); c.setLocation(req.location()); c.setWebsite(req.website());
        return toResponse(companyRepository.save(c));
    }

    public List<CompanyResponse> findAll() { return companyRepository.findAll().stream().map(this::toResponse).toList(); }

    public CompanyResponse findById(Long id) { return toResponse(get(id)); }

    public CompanyResponse update(Long id, CompanyRequest req) {
        Company c = get(id);
        c.setName(req.name()); c.setLocation(req.location()); c.setWebsite(req.website());
        return toResponse(companyRepository.save(c));
    }

    public void delete(Long id) { companyRepository.delete(get(id)); }

    private Company get(Long id) { return companyRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Company not found: " + id)); }
    private CompanyResponse toResponse(Company c) { return new CompanyResponse(c.getId(), c.getName(), c.getLocation(), c.getWebsite()); }
}
