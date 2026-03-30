package ru.example.portalmodulith.profile.api;

import ru.example.portalmodulith.employee.api.EmployeeView;

import java.time.LocalDate;

/**
 * ДТО для вывода профиля сотрудника на фронт
 * @param employeeId
 * @param firstName
 * @param middleName
 * @param lastName
 * @param fullName
 * @param corporateEmail
 * @param phone
 * @param phoneVerified
 * @param workFormat
 * @param hireDate
 * @param terminationDate
 * @param activityStatus
 * @param managerId
 * @param departmentId
 * @param teamId
 * @param positionId
 */
public record MyProfileResponse(
        Long employeeId,
        String firstName,
        String middleName,
        String lastName,
        String fullName,
        String corporateEmail,
        String phone,
        boolean phoneVerified,
        String workFormat,
        LocalDate hireDate,
        LocalDate terminationDate,
        String activityStatus,
        Long managerId,
        Long departmentId,
        Long teamId,
        Long positionId
) {

    public static MyProfileResponse from(EmployeeView employee) {
        return new MyProfileResponse(
                employee.id(),
                employee.firstName(),
                employee.middleName(),
                employee.lastName(),
                employee.fullName(),
                employee.corporateEmail(),
                employee.phone(),
                employee.phoneVerified(),
                employee.workFormat(),
                employee.hireDate(),
                employee.terminationDate(),
                employee.activityStatus(),
                employee.managerId(),
                employee.departmentId(),
                employee.teamId(),
                employee.positionId()
        );
    }
}