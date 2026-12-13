package org.lich.restful.employee.v1.controller;

import jakarta.validation.Valid;
import org.lich.restful.employee.v1.model.CreateEmployeeRequest;
import org.lich.restful.employee.v1.model.Employee;
import org.lich.restful.employee.v1.service.EmployeeService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    private final EmployeeService service;

    public EmployeeController(EmployeeService service) { this.service = service; }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Employee create(@Valid @RequestBody CreateEmployeeRequest request) {
        return service.create(request);
    }

    @GetMapping
    public List<Employee> findAll() { return service.findAll(); }

    @GetMapping("/{id}")
    public Employee findById(@PathVariable Long id) { return service.findById(id); }
}
