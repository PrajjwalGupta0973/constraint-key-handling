package com.prajjwal.constraint_key_handling.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.prajjwal.constraint_key_handling.entity.Company;

public interface CompanyRepository extends JpaRepository<Company, Long> {

}
