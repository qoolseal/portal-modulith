package ru.example.portalmodulith.employee.api;

import ru.example.portalmodulith.employee.domain.Employee;

import java.time.LocalDate;

/**
 * Отображение полной информации о сотруднике
 * @param id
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
public record EmployeeView(
        Long id,
        String firstName,
        String middleName,
        String lastName,
        String fullName,
        String corporateEmail,
        String phone,
        boolean phoneVerified,
        String source,
        String workFormat,
        LocalDate hireDate,
        LocalDate terminationDate,
        String activityStatus,
        Long managerId,
        Long departmentId,
        Long teamId,
        Long positionId
) {
    public static EmployeeView from(Employee employee) {
        return new EmployeeView(
                employee.getId(),
                employee.getFirstName(),
                employee.getMiddleName(),
                employee.getLastName(),
                buildFullName(employee),
                employee.getCorporateEmail(),
                employee.getPhone(),
                employee.isPhoneVerified(),
                employee.getSource() != null ? employee.getSource().name() : null,
                employee.getWorkFormat() != null ? employee.getWorkFormat().name() : null,
                employee.getHireDate(),
                employee.getTerminationDate(),
                employee.getActivityStatus() != null ? employee.getActivityStatus().name() : null,
                employee.getManager() != null ? employee.getManager().getId() : null,
                employee.getDepartmentId(),
                employee.getTeamId(),
                employee.getPositionId()
        );
    }

    private static String buildFullName(Employee employee) {
        StringBuilder sb = new StringBuilder();

        // фамилия
        if (employee.getLastName() != null && !employee.getLastName().isBlank()) {
            sb.append(employee.getLastName().trim());
        }
        // имя
        if (employee.getFirstName() != null && !employee.getFirstName().isBlank()) {
            if (!sb.isEmpty()) {
                sb.append(' ');
            }
            sb.append(employee.getFirstName().trim());
        }
        // отчество
        if (employee.getMiddleName() != null && !employee.getMiddleName().isBlank()) {
            if (!sb.isEmpty()) {
                sb.append(' ');
            }
            sb.append(employee.getMiddleName().trim());
        }

        return sb.toString();
    }
}
