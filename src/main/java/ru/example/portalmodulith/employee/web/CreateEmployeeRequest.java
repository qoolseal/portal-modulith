package ru.example.portalmodulith.employee.web;

import java.time.LocalDate;

/**
 * ДТО HTTP запроса на создание сотрудника
 * @param firstName
 * @param middleName
 * @param lastName
 * @param corporateEmail
 * @param phone
 * @param departmentId
 * @param teamId
 * @param positionId
 * @param hireDate
 */
public record CreateEmployeeRequest(
        String firstName,
        String middleName,
        String lastName,
        String corporateEmail,
        String phone,
        Long departmentId,
        Long teamId,
        Long positionId,
        LocalDate hireDate
) {
}
