package com.placement.system.controller;

import com.placement.system.entity.Company;
import com.placement.system.repository.CompanyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/companies")
public class CompanyController {

    @Autowired
    private CompanyRepository repo;

    @PostMapping
    public Company addCompany(@RequestBody Company c) {
        return repo.save(c);
    }

    @GetMapping
    public List<Company> getAllCompanies() {
        return repo.findAll();
    }
}