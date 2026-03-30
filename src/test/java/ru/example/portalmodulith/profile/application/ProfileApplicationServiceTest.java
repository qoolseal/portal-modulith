package ru.example.portalmodulith.profile.application;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import ru.example.portalmodulith.employee.api.EmployeeView;
import ru.example.portalmodulith.profile.api.MyProfileResponse;
import ru.example.portalmodulith.profile.application.adapters.employee.EmployeeReaderPort;
import ru.example.portalmodulith.profile.application.adapters.identity.IdentityReaderPort;

import java.time.LocalDate;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class ProfileApplicationServiceTest {

    private IdentityReaderPort identityReaderPort;
    private EmployeeReaderPort employeeReaderPort;
    private ProfileApplicationService profileApplicationService;


    @BeforeEach
    void setUp() {
        identityReaderPort = Mockito.mock(IdentityReaderPort.class);
        employeeReaderPort = Mockito.mock(EmployeeReaderPort.class);
        profileApplicationService = new ProfileApplicationService(employeeReaderPort, identityReaderPort);
    }

    @Test
    void shouldReturnMyProfile() {
        when(identityReaderPort.currentEmployeeId()).thenReturn(10L);
        when(employeeReaderPort.findById(10L)).thenReturn(Optional.of(
                new EmployeeView(
                        10L,
                        "Иван",
                        "Иванович",
                        "Петров",
                        "Петров Иван Иванович",
                        "ivan.petrov@company.local",
                        "+79990000000",
                        true,
                        "MANUAL",
                        "REMOTE",
                        LocalDate.of(2024, 1, 10),
                        null,
                        "ACTIVE",
                        3L,
                        100L,
                        200L,
                        300L
                )
        ));

        MyProfileResponse result = profileApplicationService.getMyProfile();

        verify(identityReaderPort).ensureCurrentUserLinked();

        assertThat(result.employeeId()).isEqualTo(10L);
        assertThat(result.fullName()).isEqualTo("Петров Иван Иванович");
        assertThat(result.corporateEmail()).isEqualTo("ivan.petrov@company.local");
        assertThat(result.workFormat()).isEqualTo("REMOTE");
        assertThat(result.activityStatus()).isEqualTo("ACTIVE");
    }
}