package org.lich.restful.employee.v1.service;

import io.micrometer.core.instrument.MeterRegistry;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lich.restful.employee.v1.exception.EmployeeNotFoundException;
import org.lich.restful.employee.v1.repo.EmployeeRepository;
import org.lich.restful.employee.v1.model.CreateEmployeeRequest;
import org.lich.restful.employee.v1.model.Employee;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EmployeeService {
    private static final Logger log = LogManager.getLogger(EmployeeService.class);
    private final EmployeeRepository repository;
    private final MeterRegistry meterRegistry;

    public EmployeeService(EmployeeRepository repository, MeterRegistry meterRegistry) {
        this.repository = repository;
        this.meterRegistry = meterRegistry;
    }

    public Employee create(CreateEmployeeRequest request) {
        Employee saved = repository.save(new Employee(null, request.name(), request.email()));
        meterRegistry.counter("employee.created").increment();
        log.info("Created employee id={} name={}", saved.id(), saved.name());
        return saved;
    }

    public List<Employee> findAll() {
        List<Employee> result = repository.findAll();
        log.debug("Retrieved {} employees", result.size());
        return result;
    }

    public Employee findById(Long id) {
        return repository.findById(id).orElseThrow(() -> {
            log.warn("Employee not found id={}", id);
            return new EmployeeNotFoundException(id);
        });
    }
}
