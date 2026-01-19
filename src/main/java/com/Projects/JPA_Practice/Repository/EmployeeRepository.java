package com.Projects.JPA_Practice.Repository;

import com.Projects.JPA_Practice.Entity.Employee;
import org.hibernate.query.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.awt.print.Pageable;
import java.util.List;

public interface  EmployeeRepository extends JpaRepository<Employee, Long> {

}
