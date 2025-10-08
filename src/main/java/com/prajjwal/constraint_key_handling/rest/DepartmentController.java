package com.prajjwal.constraint_key_handling.rest;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.prajjwal.constraint_key_handling.entity.Department;
import com.prajjwal.constraint_key_handling.service.DepartmentService;

import lombok.AllArgsConstructor;


@RestController
@RequestMapping("/api/v1/department")
@AllArgsConstructor
public class DepartmentController {

    private DepartmentService departmentService;
    @PostMapping
    public ResponseEntity<Department> createDepartement(@RequestBody Department department) {
        
        return ResponseEntity.ok(departmentService.createNewDepartment(department));
    }
    
}
