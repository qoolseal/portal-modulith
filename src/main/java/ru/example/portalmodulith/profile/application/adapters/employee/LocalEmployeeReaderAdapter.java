package ru.example.portalmodulith.profile.application.adapters.employee;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import ru.example.portalmodulith.bootstrap.conditional.ConditionalOnModuleLocal;
import ru.example.portalmodulith.employee.api.EmployeeDirectory;
import ru.example.portalmodulith.employee.api.EmployeeView;

import java.util.Optional;

@Component
@RequiredArgsConstructor
@ConditionalOnModuleLocal("employee")
public class LocalEmployeeReaderAdapter implements EmployeeReaderPort {

    private final EmployeeDirectory employeeDirectory;

    @Override
    public Optional<EmployeeView> findById(Long employeeId) {
        return employeeDirectory.findById(employeeId);
    }
}
