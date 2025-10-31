package com.javabackend.ems.repository;

import com.javabackend.ems.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {


    void deleteById(Long employeeId);
}
