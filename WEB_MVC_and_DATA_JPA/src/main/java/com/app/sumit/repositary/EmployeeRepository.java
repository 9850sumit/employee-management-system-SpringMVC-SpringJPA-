package com.app.sumit.repositary;

import java.awt.print.Pageable;

import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;

import com.app.sumit.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

	

}
