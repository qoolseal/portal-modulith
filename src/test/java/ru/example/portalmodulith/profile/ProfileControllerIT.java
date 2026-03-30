package ru.example.portalmodulith.profile;

import org.jetbrains.annotations.NotNull;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors;
import org.springframework.test.web.servlet.MockMvc;
import ru.example.portalmodulith.AbstractIntegrationTest;
import ru.example.portalmodulith.TestcontainersConfiguration;
import ru.example.portalmodulith.employee.domain.Employee;
import ru.example.portalmodulith.employee.domain.EmployeeRepository;
import ru.example.portalmodulith.employee.domain.enums.ActivityStatus;
import ru.example.portalmodulith.employee.domain.enums.WorkFormat;
import ru.example.portalmodulith.identity.domain.UserAccount;
import ru.example.portalmodulith.identity.domain.UserAccountRepository;

import java.time.LocalDate;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class ProfileControllerIT extends AbstractIntegrationTest {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private UserAccountRepository userAccountRepository;

    @BeforeEach
    void setUp() {
        userAccountRepository.deleteAll();
        employeeRepository.deleteAll();
    }

    @Test
    void shouldReturnCurrentUserProfile() throws Exception {
        Employee employee = getEmployee();

        employee = employeeRepository.save(employee);

        UserAccount account = new UserAccount();
        account.setProvider("KEYCLOAK");
        account.setSubject("sub-123");
        account.setUsername("ivan.petrov");
        account.setEmail("ivan.petrov@company.local");
        account.setEmployeeId(employee.getId());
        account.setEnabled(true);

        userAccountRepository.save(account);

        mockMvc.perform(get("/api/profile/me")
                        .with(SecurityMockMvcRequestPostProcessors.jwt()
                                .jwt(jwt -> jwt
                                        .subject("sub-123")
                                        .claim("preferred_username", "ivan.petrov")
                                        .claim("email", "ivan.petrov@company.local")
                                )))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.employeeId").value(employee.getId()))
                .andExpect(jsonPath("$.firstName").value("Иван"))
                .andExpect(jsonPath("$.lastName").value("Петров"))
                .andExpect(jsonPath("$.corporateEmail").value("ivan.petrov@company.local"))
                .andExpect(jsonPath("$.workFormat").value("REMOTE"))
                .andExpect(jsonPath("$.activityStatus").value("ACTIVE"));
    }

    private static @NotNull Employee getEmployee() {
        Employee employee = new Employee();
        employee.setFirstName("Иван");
        employee.setMiddleName("Иванович");
        employee.setLastName("Петров");
        employee.setCorporateEmail("ivan.petrov@company.local");
        employee.setPhone("+79990000000");
        employee.setPhoneVerified(true);
        employee.setWorkFormat(WorkFormat.REMOTE);
        employee.setHireDate(LocalDate.of(2024, 1, 10));
        employee.setActivityStatus(ActivityStatus.ACTIVE);
        employee.setDepartmentId(100L);
        employee.setTeamId(200L);
        employee.setPositionId(300L);
        return employee;
    }
}