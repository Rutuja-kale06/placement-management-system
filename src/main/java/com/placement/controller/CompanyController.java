package com.placement.controller;

import com.placement.dto.*;
import com.placement.service.CompanyService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/companies")
public class CompanyController {
    private final CompanyService companyService;
    public CompanyController(CompanyService companyService) { this.companyService = companyService; }

    @PostMapping
    public ResponseEntity<CompanyResponse> create(@Valid @RequestBody CompanyRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(companyService.create(req));
    }
    @GetMapping
    public List<CompanyResponse> all() { return companyService.findAll(); }
    @GetMapping("/{id}")
    public CompanyResponse one(@PathVariable Long id) { return companyService.findById(id); }
    @PutMapping("/{id}")
    public CompanyResponse update(@PathVariable Long id, @Valid @RequestBody CompanyRequest req) { return companyService.update(id, req); }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) { companyService.delete(id); return ResponseEntity.noContent().build(); }
}
