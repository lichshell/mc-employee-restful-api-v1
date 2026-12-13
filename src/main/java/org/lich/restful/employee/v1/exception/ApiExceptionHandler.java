package org.lich.restful.employee.v1.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class ApiExceptionHandler {
    @ExceptionHandler(EmployeeNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse notFound(EmployeeNotFoundException ex) {
        return new ErrorResponse(ex.getMessage());
    }
    public record ErrorResponse(String message) {}
}
