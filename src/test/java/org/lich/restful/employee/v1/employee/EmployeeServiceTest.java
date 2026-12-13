package org.lich.restful.employee.v1.employee;

import io.micrometer.core.instrument.simple.SimpleMeterRegistry;
import org.junit.jupiter.api.Test;
import org.lich.restful.employee.v1.exception.EmployeeNotFoundException;
import org.lich.restful.employee.v1.model.CreateEmployeeRequest;
import org.lich.restful.employee.v1.model.Employee;
import org.lich.restful.employee.v1.repo.EmployeeRepository;
import org.lich.restful.employee.v1.service.EmployeeService;

import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class EmployeeServiceTest {
    private final EmployeeRepository repository = mock(EmployeeRepository.class);
    private final SimpleMeterRegistry meters = new SimpleMeterRegistry();
    private final EmployeeService service = new EmployeeService(repository, meters);

    @Test
    void create_savesEmployee_andIncrementsMetric() {
        when(repository.save(any())).thenAnswer(inv -> {
            Employee e = inv.getArgument(0);
            return new Employee(1L, e.name(), e.email());
        });
        Employee result = service.create(new CreateEmployeeRequest("Asha", "asha@example.com"));
        assertEquals(1L, result.id());
        assertEquals("Asha", result.name());
        assertEquals(1.0, meters.counter("employee.created").count());
        verify(repository).save(any(Employee.class));
    }

    @Test
    void findById_whenMissing_throwsNotFound() {
        when(repository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(EmployeeNotFoundException.class, () -> service.findById(99L));
    }
}
