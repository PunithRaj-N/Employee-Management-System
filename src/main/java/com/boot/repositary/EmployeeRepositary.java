package com.boot.repositary;

import org.springframework.data.jpa.repository.JpaRepository;

import com.boot.entity.Employee;

public interface EmployeeRepositary extends JpaRepository<Employee, Integer> {

}
