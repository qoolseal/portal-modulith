package ru.example.portalmodulith.employee.api;

/**
 * Вызовы создания и редактирования сотрудников между модулями
 */
public interface EmployeeAdministration {
    CreatedEmployeeResult createEmployee(CreateEmployeeCommand command);
}
