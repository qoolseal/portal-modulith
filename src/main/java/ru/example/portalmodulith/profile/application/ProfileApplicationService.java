package ru.example.portalmodulith.profile.application;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.example.portalmodulith.profile.api.MyProfileResponse;
import ru.example.portalmodulith.profile.application.adapters.employee.EmployeeReaderPort;
import ru.example.portalmodulith.profile.application.adapters.identity.IdentityReaderPort;

/**
 * Методы работы в профиле сотрудника
 */
@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ProfileApplicationService {

    private final EmployeeReaderPort employeeReaderPort;
    private final IdentityReaderPort identityReaderPort;

    public MyProfileResponse getMyProfile() {
        identityReaderPort.ensureCurrentUserLinked();

        Long employeeId = identityReaderPort.currentEmployeeId();
        log.info("Loading employee profile for {}", employeeId);

        var employee = employeeReaderPort.findById(employeeId)
                .orElseThrow(() -> new IllegalStateException("Employee not found"));
        log.info("Current employee profile loaded successfully, employeeId = {}", employeeId);

        return MyProfileResponse.from(employee);
    }
}
