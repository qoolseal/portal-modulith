package ru.example.portalmodulith.employee.web;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.web.servlet.MockMvc;
import ru.example.portalmodulith.AbstractIntegrationTest;
import ru.example.portalmodulith.employee.domain.EmployeeRepository;
import ru.example.portalmodulith.identity.domain.UserAccount;
import ru.example.portalmodulith.identity.domain.UserAccountRepository;

import java.time.Instant;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


class EmployeeAdminControllerIT extends AbstractIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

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
    void shouldCreateEmployeeByAdminAndThenReturnProfileForLinkedUser() throws Exception {
        // language=json
        String createEmployeeJson = """
                {
                  "firstName": "Иван",
                  "middleName": "Иванович",
                  "lastName": "Петров",
                  "corporateEmail": "ivan.petrov@company.local",
                  "phone": "+79990000000",
                  "departmentId": 100,
                  "teamId": 200,
                  "positionId": 300,
                  "hireDate": "2024-01-10"
                }
                """;

        var createResult = mockMvc.perform(post("/api/admin/employees")
                        .with(jwt().authorities(() -> "ROLE_ADMIN"))
                        .contentType("application/json")
                        .content(createEmployeeJson))
                .andDo(print())
                .andExpect(status().isCreated())
                .andExpect(content().contentTypeCompatibleWith("application/json"))
                .andExpect(jsonPath("$.employeeId").isNumber())
                .andReturn();

        String createResponseJson = createResult.getResponse().getContentAsString();
        JsonNode createResponseNode = objectMapper.readTree(createResponseJson);
        long employeeId = createResponseNode.get("employeeId").asLong();

        assertThat(employeeRepository.findById(employeeId)).isPresent();

        UserAccount userAccount = new UserAccount();
        userAccount.setProvider("KEYCLOAK");
        userAccount.setSubject("sub-123");
        userAccount.setUsername("ivan.petrov");
        userAccount.setEmail("ivan.petrov@company.local");
        userAccount.setEmployeeId(employeeId);
        userAccount.setEnabled(true);
        userAccount.setCreatedAt(Instant.now());
        userAccount.setUpdatedAt(Instant.now());

        userAccountRepository.save(userAccount);

        var profileResult = mockMvc.perform(get("/api/profile/me")
                        .with(jwt().jwt(jwt -> jwt
                                .subject("sub-123")
                                .claim("preferred_username", "ivan.petrov")
                                .claim("email", "ivan.petrov@company.local"))))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith("application/json"))
                .andExpect(jsonPath("$.employeeId").value(employeeId))
                .andExpect(jsonPath("$.firstName").value("Иван"))
                .andExpect(jsonPath("$.middleName").value("Иванович"))
                .andExpect(jsonPath("$.lastName").value("Петров"))
                .andExpect(jsonPath("$.fullName").value("Петров Иван Иванович"))
                .andExpect(jsonPath("$.corporateEmail").value("ivan.petrov@company.local"))
                .andExpect(jsonPath("$.phone").value("+79990000000"))
                .andExpect(jsonPath("$.departmentId").value(100))
                .andExpect(jsonPath("$.teamId").value(200))
                .andExpect(jsonPath("$.positionId").value(300))
                .andReturn();

        String profileResponseJson = profileResult.getResponse().getContentAsString();
        System.out.println("PROFILE RESPONSE JSON = " + profileResponseJson);
    }
}