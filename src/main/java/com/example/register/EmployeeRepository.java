package com.example.register;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

public interface EmployeeRepository 
    extends CrudRepository<Employee, Long> {
    
    // ✅ Spring AUTO-CREATES these methods:
    // - save(Employee)
    // - findById(Long)
    // - findAll()
    // - deleteById(Long)
    // - count()
    // - existsById(Long)
    
    // ✅ Add custom methods - Spring AUTO-CREATES them:
    List<Employee> findByTech(String tech);
    List<Employee> findByName(String name);
    List<Employee> findBySalaryGreaterThan(Double salary);
    List<Employee> findByNameContaining(String keyword);
}