package org.lich.restful.employee.v1.repo;

import org.lich.restful.employee.v1.model.Employee;

import java.util.List;
import java.util.Optional;

public interface EmployeeRepository {
    Employee save(Employee employee);
    List<Employee> findAll();
    Optional<Employee> findById(Long id);
}
