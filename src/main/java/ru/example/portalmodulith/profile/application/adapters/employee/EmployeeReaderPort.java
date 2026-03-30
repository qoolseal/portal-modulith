package ru.example.portalmodulith.profile.application.adapters.employee;

import ru.example.portalmodulith.employee.api.EmployeeView;

import java.util.Optional;

public interface EmployeeReaderPort {
    Optional<EmployeeView> findById(Long employeeId);
}
