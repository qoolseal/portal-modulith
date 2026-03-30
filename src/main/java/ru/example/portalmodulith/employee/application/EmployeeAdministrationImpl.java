package ru.example.portalmodulith.employee.application;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.example.portalmodulith.employee.api.CreateEmployeeCommand;
import ru.example.portalmodulith.employee.api.CreatedEmployeeResult;
import ru.example.portalmodulith.employee.api.EmployeeAdministration;
import ru.example.portalmodulith.employee.domain.Employee;
import ru.example.portalmodulith.employee.domain.EmployeeRepository;
import ru.example.portalmodulith.employee.domain.enums.ActivityStatus;
import ru.example.portalmodulith.employee.domain.enums.EmployeeSource;
import ru.example.portalmodulith.employee.domain.enums.WorkFormat;

/**
 * Реализация методов для редактирования данных сотрудников
 */
@Service
@Transactional
@RequiredArgsConstructor
public class EmployeeAdministrationImpl implements EmployeeAdministration {

    private final EmployeeRepository employeeRepository;

    @Override
    public CreatedEmployeeResult createEmployee(CreateEmployeeCommand command) {
        // проверки на уникальность почты, существование кодов отдела/команды/должности

        Employee employee = new Employee();
        employee.setFirstName(command.firstName());
        employee.setMiddleName(command.middleName());
        employee.setLastName(command.lastName());
        employee.setCorporateEmail(command.corporateEmail());
        employee.setPhone(command.phone());
        employee.setDepartmentId(command.departmentId());
        employee.setTeamId(command.teamId());
        employee.setPositionId(command.positionId());
        employee.setHireDate(command.hireDate());

        employee.setPhoneVerified(false);
        employee.setWorkFormat(WorkFormat.UNDEFINED);
        employee.setActivityStatus(ActivityStatus.UNDEFINED);
        employee.setSource(EmployeeSource.valueOf(command.source()));

        employee = employeeRepository.save(employee);

        return new CreatedEmployeeResult(employee.getId());
    }
}
