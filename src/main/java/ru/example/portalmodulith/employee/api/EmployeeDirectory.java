package ru.example.portalmodulith.employee.api;

import java.util.List;
import java.util.Optional;

/**
 * Чтение информации из модуля сотрудников
 */
public interface EmployeeDirectory {
    Optional<EmployeeView> findById(Long employeeId);
    List<EmployeeView> findByCorporateEmail(String corporateEmail);
    List<EmployeeView> findAll();

}
