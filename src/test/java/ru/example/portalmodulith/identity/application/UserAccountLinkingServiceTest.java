package ru.example.portalmodulith.identity.application;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.context.ApplicationEventPublisher;
import ru.example.portalmodulith.employee.api.EmployeeDirectory;
import ru.example.portalmodulith.identity.api.CurrentUser;
import ru.example.portalmodulith.identity.domain.UserAccount;
import ru.example.portalmodulith.identity.domain.UserAccountRepository;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

class UserAccountLinkingServiceTest {

    private CurrentUser currentUser;
    private UserAccountRepository userAccountRepository;
    private UserAccountLinkingService userAccountLinkingService;
    private EmployeeDirectory employeeDirectory;
    private ApplicationEventPublisher applicationEventPublisher;

    @BeforeEach
    void setUp() {
        currentUser = Mockito.mock(CurrentUser.class);
        userAccountRepository = Mockito.mock(UserAccountRepository.class);
        employeeDirectory = Mockito.mock(EmployeeDirectory.class);
        applicationEventPublisher = Mockito.mock(ApplicationEventPublisher.class);
        userAccountLinkingService = new UserAccountLinkingService(
                currentUser, userAccountRepository, employeeDirectory, applicationEventPublisher);
    }

    @Test
    void shouldReturnEmployeeIdForCurrentUser() {
        UserAccount userAccount = new UserAccount();
        userAccount.setProvider("KEYCLOAK");
        userAccount.setSubject("subject-123");
        userAccount.setEmployeeId(55L);
        userAccount.setEnabled(true);

        when(currentUser.subject()).thenReturn("subject-123");
        when(userAccountRepository.findByProviderAndSubject("KEYCLOAK", "subject-123"))
                .thenReturn(Optional.of(userAccount));

        Long result = userAccountLinkingService.currentEmployeeId();

        assertThat(result).isEqualTo(55L);
    }

    @Test
    void shouldThrowWhenUserAccountNotFound() {
        when(currentUser.subject()).thenReturn("missing-subject");
        when(userAccountRepository.findByProviderAndSubject("KEYCLOAK", "missing-subject"))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() -> userAccountLinkingService.currentEmployeeId())
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("not linked");
    }

    @Test
    void shouldThrowWhenUserAccountDisabled() {
        UserAccount userAccount = new UserAccount();
        userAccount.setProvider("KEYCLOAK");
        userAccount.setSubject("subject-123");
        userAccount.setEmployeeId(55L);
        userAccount.setEnabled(false);

        when(currentUser.subject()).thenReturn("subject-123");
        when(userAccountRepository.findByProviderAndSubject("KEYCLOAK", "subject-123"))
                .thenReturn(Optional.of(userAccount));

        assertThatThrownBy(() -> userAccountLinkingService.currentEmployeeId())
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("not linked");
    }
}
