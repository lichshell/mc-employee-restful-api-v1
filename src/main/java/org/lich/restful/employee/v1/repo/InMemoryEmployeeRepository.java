package org.lich.restful.employee.v1.repo;

import org.lich.restful.employee.v1.model.Employee;
import org.lich.restful.employee.v1.repo.EmployeeRepository;
import org.springframework.stereotype.Repository;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemoryEmployeeRepository implements EmployeeRepository {
    private final Map<Long, Employee> employees = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong();

    @Override
    public Employee save(Employee employee) {
        long id = employee.id() == null ? sequence.incrementAndGet() : employee.id();
        Employee saved = new Employee(id, employee.name(), employee.email());
        employees.put(id, saved);
        return saved;
    }
    @Override
    public List<Employee> findAll() {
        return employees.values().stream().sorted(Comparator.comparing(Employee::id)).toList();
    }
    @Override
    public Optional<Employee> findById(Long id) {
        return Optional.ofNullable(employees.get(id));
    }
}
