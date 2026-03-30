package ru.example.portalmodulith.employee.api;

import java.time.LocalDate;

/**
 * Команда создания нового сотрудника
 * @param firstName
 * @param middleName
 * @param lastName
 * @param corporateEmail
 * @param phone
 * @param departmentId
 * @param teamId
 * @param positionId
 * @param hireDate
 * @param source
 */
public record CreateEmployeeCommand(
        String firstName,
        String middleName,
        String lastName,
        String corporateEmail,
        String phone,
        Long departmentId,
        Long teamId,
        Long positionId,
        LocalDate hireDate,
        String source
) {
}
