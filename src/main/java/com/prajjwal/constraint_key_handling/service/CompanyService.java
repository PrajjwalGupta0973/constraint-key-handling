package com.prajjwal.constraint_key_handling.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.prajjwal.constraint_key_handling.entity.Company;
import com.prajjwal.constraint_key_handling.repository.CompanyRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class CompanyService {

    private CompanyRepository companyRepository;
    
    public List<Company> getAllCompanies() {
        return companyRepository.findAll();
    }
}
