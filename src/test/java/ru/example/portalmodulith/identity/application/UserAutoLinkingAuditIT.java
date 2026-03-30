package ru.example.portalmodulith.identity.application;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import ru.example.portalmodulith.AbstractIntegrationTest;
import ru.example.portalmodulith.audit.domain.AuditLogEntry;
import ru.example.portalmodulith.audit.domain.AuditLogEntryRepository;
import ru.example.portalmodulith.employee.domain.Employee;
import ru.example.portalmodulith.employee.domain.EmployeeRepository;
import ru.example.portalmodulith.employee.domain.enums.ActivityStatus;
import ru.example.portalmodulith.employee.domain.enums.EmployeeSource;
import ru.example.portalmodulith.employee.domain.enums.WorkFormat;
import ru.example.portalmodulith.identity.api.CurrentUser;
import ru.example.portalmodulith.identity.api.UserAccountLinking;
import ru.example.portalmodulith.identity.domain.UserAccountRepository;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.BDDMockito.given;

public class UserAutoLinkingAuditIT extends AbstractIntegrationTest {
    @Autowired
    private UserAccountLinking userAccountLinking;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private UserAccountRepository userAccountRepository;

    @Autowired
    private AuditLogEntryRepository auditLogEntryRepository;

    @MockBean
    private CurrentUser currentUser;

    @BeforeEach
    void setUp() {
        auditLogEntryRepository.deleteAll();
        userAccountRepository.deleteAll();
        employeeRepository.deleteAll();
    }

    @Test
    void shouldPublishLinkEventAndPersistAuditLog() {
        Employee employee = new Employee();
        employee.setFirstName("Иван");
        employee.setMiddleName("Иванович");
        employee.setLastName("Петров");
        employee.setCorporateEmail("ivan.petrov@company.local");
        employee.setPhone("+79990000000");
        employee.setPhoneVerified(false);
        employee.setWorkFormat(WorkFormat.UNDEFINED);
        employee.setHireDate(LocalDate.of(2024, 1, 10));
        employee.setActivityStatus(ActivityStatus.ACTIVE);
        employee.setDepartmentId(100L);
        employee.setTeamId(200L);
        employee.setPositionId(300L);
        employee.setSource(EmployeeSource.MANUAL);

        Employee finalEmployee = employeeRepository.save(employee);

        given(currentUser.subject()).willReturn("sub-123");
        given(currentUser.username()).willReturn("ivan.petrov");
        given(currentUser.email()).willReturn("ivan.petrov@company.local");

        userAccountLinking.ensureCurrentUserLinked();

        assertThat(userAccountRepository.findByProviderAndSubject("KEYCLOAK", "sub-123"))
                .isPresent()
                .get()
                .satisfies(account -> {
                    assertThat(account.getEmployeeId()).isEqualTo(finalEmployee.getId());
                    assertThat(account.isEnabled()).isTrue();
                });

        List<AuditLogEntry> entries = auditLogEntryRepository.findAllByOrderByIdAsc();

        assertThat(entries).hasSize(1);

        AuditLogEntry entry = entries.getFirst();
        assertThat(entry.getEventType()).isEqualTo("USER_ACCOUNT_LINKED");
        assertThat(entry.getEntityType()).isEqualTo("UserAccount");
        assertThat(entry.getActor()).isEqualTo("sub-123");
        assertThat(entry.getDetails()).contains("employeeId=" + employee.getId());
        assertThat(entry.getDetails()).contains("ivan.petrov");
        assertThat(entry.getDetails()).contains("ivan.petrov@company.local");
    }
}
