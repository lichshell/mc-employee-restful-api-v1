package org.lich.restful.employee.v1.employee;

import jakarta.validation.Valid;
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
