package com.prajjwal.constraint_key_handling.rest;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.prajjwal.constraint_key_handling.entity.Company;
import com.prajjwal.constraint_key_handling.service.CompanyService;

import lombok.AllArgsConstructor;


@RestController
@RequestMapping("/api/v1/company")
@AllArgsConstructor
public class CompanyController {

    private CompanyService companyService;
    
    @GetMapping
    public ResponseEntity<List<Company>> getMethodName() {
        return ResponseEntity.ok(companyService.getAllCompanies());
    }
    
}
