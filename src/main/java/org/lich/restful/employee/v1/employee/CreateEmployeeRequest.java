package org.lich.restful.employee.v1.employee;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record CreateEmployeeRequest(
        @NotBlank String name,
        @NotBlank @Email String email
) {}
