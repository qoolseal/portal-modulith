package ru.example.portalmodulith.employee.web;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import ru.example.portalmodulith.employee.api.*;
import ru.example.portalmodulith.employee.domain.enums.EmployeeSource;

import java.util.List;

/**
 * Endpoints для админки
 */
@Slf4j
@RestController
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
@RequestMapping("/api/admin/employees")
public class EmployeeAdminController {

    private final EmployeeDirectory service;
    private final EmployeeAdministration adminService;

    @GetMapping
    public List<EmployeeView> getAllEmployees() {
        log.info("Admin request all employees");
        return service.findAll();
    }

    @GetMapping("/{id}")
    public EmployeeView getEmployeeById(@PathVariable long id) {
        log.info("Admin request employee by id {}", id);
        return service.findById(id)
                .orElseThrow(() -> new IllegalStateException("Employee not found"));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CreatedEmployeeResult createEmployee(@RequestBody CreateEmployeeRequest request) {
        log.info("Admin request create new employee {}", request);
        return adminService.createEmployee(new CreateEmployeeCommand(
                request.firstName(),
                request.middleName(),
                request.lastName(),
                request.corporateEmail(),
                request.phone(),
                request.departmentId(),
                request.teamId(),
                request.positionId(),
                request.hireDate(),
                EmployeeSource.MANUAL.name()
        ));
    }
}
