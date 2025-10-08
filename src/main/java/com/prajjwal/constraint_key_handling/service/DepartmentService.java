package com.prajjwal.constraint_key_handling.service;

import org.hibernate.exception.ConstraintViolationException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpServerErrorException;

import com.prajjwal.constraint_key_handling.common.Constants;
import com.prajjwal.constraint_key_handling.entity.Department;
import com.prajjwal.constraint_key_handling.repository.DepartmentRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class DepartmentService {

    private DepartmentRepository departmentRepository;

    public Department createNewDepartment(Department department) {
        try {
            return departmentRepository.save(department);
        } catch (DataIntegrityViolationException e) {
            String name = null;
            if(e.getCause() instanceof ConstraintViolationException c) {
               name = c.getConstraintName();
               if(Constants.DEPARTMENT_TO_COMPANY_CONSTRAINT.equals(name)) {
                   System.out.println("Successfully caught "+name);
               }else {
                   System.out.println("Catching constraints failed!");
               }
            }
            throw new HttpServerErrorException(HttpStatus.INTERNAL_SERVER_ERROR, e.getMessage()+name);
        }
    }
}
