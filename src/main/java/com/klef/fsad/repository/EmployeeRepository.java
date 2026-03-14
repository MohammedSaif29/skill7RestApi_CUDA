package com.klef.fsad.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.klef.fsad.entity.Employee;
public interface EmployeeRepository extends JpaRepository<Employee, Long> {}
