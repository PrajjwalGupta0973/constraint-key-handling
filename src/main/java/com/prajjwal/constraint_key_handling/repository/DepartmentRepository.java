package com.prajjwal.constraint_key_handling.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import com.prajjwal.constraint_key_handling.entity.Department;

@Service
public interface DepartmentRepository extends JpaRepository<Department, Long> {

}
