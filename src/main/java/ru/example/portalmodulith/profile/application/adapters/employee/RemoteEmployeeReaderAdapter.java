package ru.example.portalmodulith.profile.application.adapters.employee;


import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
import ru.example.portalmodulith.bootstrap.conditional.ConditionalOnModuleRemote;
import ru.example.portalmodulith.employee.api.EmployeeView;

import java.util.Optional;

@Component
@RequiredArgsConstructor
@Primary
@ConditionalOnModuleRemote("employee")
public class RemoteEmployeeReaderAdapter implements EmployeeReaderPort{

    @Override
    public Optional<EmployeeView> findById(Long employeeId) {
        // отправка сообщения в кафку
        return Optional.empty();
    }
}