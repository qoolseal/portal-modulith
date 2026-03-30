package ru.example.portalmodulith.identity.application;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import ru.example.portalmodulith.employee.api.EmployeeDirectory;
import ru.example.portalmodulith.employee.api.EmployeeView;
import ru.example.portalmodulith.identity.api.CurrentUser;
import ru.example.portalmodulith.identity.api.UserAccountLinkedToEmployeeEvent;
import ru.example.portalmodulith.identity.api.UserAccountLinking;
import ru.example.portalmodulith.identity.domain.UserAccount;
import ru.example.portalmodulith.identity.domain.UserAccountRepository;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class UserAccountLinkingService implements UserAccountLinking {

    private static final String PROVIDER = "KEYCLOAK";

    private final CurrentUser currentUser;
    private final UserAccountRepository userAccountRepository;
    private final EmployeeDirectory employeeDirectory;
    private final ApplicationEventPublisher eventPublisher;

    @Override
    public Long currentEmployeeId() {
        return userAccountRepository.findByProviderAndSubject(PROVIDER, currentUser.subject())
                .filter(UserAccount::isEnabled)
                .map(UserAccount::getEmployeeId)
                .orElseThrow(() -> new IllegalStateException(
                        "Current authenticated user is not linked to employee"
                ));
    }

    /**
     * Проверка привязки юзера к сотруднику (если не привязан, то связка по email)
     */
    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void ensureCurrentUserLinked() {
        String subject = currentUser.subject();

        boolean alreadyLinked = userAccountRepository
                .findByProviderAndSubject(PROVIDER, subject)
                .isPresent();

        if (alreadyLinked) {
            return;
        }

        String email = currentUser.email();
        if (email == null || email.isBlank()) {
            log.warn("User subject={} email is missing", currentUser.subject());
            throw new IllegalStateException("Current user email is missing, cannot link account to employee");
        }

//        log.info("User subject={} email={}, start seeking for employee", currentUser.subject(), email);

        List<Long> matchedEmployeeIds = employeeDirectory.findByCorporateEmail(email).stream()
                .map(EmployeeView::id)
                .toList();
        log.info("Found {} employee ids for user, subject={} username={}",
                matchedEmployeeIds.size(), currentUser.subject(), currentUser.username());

        if (matchedEmployeeIds.isEmpty()) {
            throw new IllegalStateException("Employee not found for current user email: " + email);
        }

        if (matchedEmployeeIds.size() > 1) {
            throw new IllegalStateException("Multiple employees found for current user email: " + email);
        }

        Long employeeId = matchedEmployeeIds.getFirst();

        userAccountRepository.findByEmployeeId(employeeId)
                .ifPresent(existing -> {
                    log.warn("UserAccount id = {} already linked to {}",
                            existing.getId(), employeeId);
                    throw new IllegalStateException("Employee is already linked to another user account");
                });

        UserAccount userAccount = new UserAccount();
        userAccount.setProvider(PROVIDER);
        userAccount.setSubject(subject);
        userAccount.setUsername(currentUser.username());
        userAccount.setEmail(email);
        userAccount.setEmployeeId(employeeId);
        userAccount.setEnabled(true);
        userAccount.setCreatedAt(Instant.now());
        userAccount.setUpdatedAt(Instant.now());

        UserAccount saved = userAccountRepository.save(userAccount);
        log.info("Linked user account: subject={}, username={}, employeeId={}",
                saved.getSubject(), saved.getUsername(), employeeId);

        eventPublisher.publishEvent(new UserAccountLinkedToEmployeeEvent(
                UUID.randomUUID(),
                saved.getId(),
                saved.getEmployeeId(),
                saved.getProvider(),
                saved.getSubject(),
                saved.getUsername(),
                saved.getEmail(),
                Instant.now()
        ));
    }

    /**
     * Метод для связки авторизованного юзера с сотрудником по employee.id
     * @param employeeId сотрудник, соответствующий аккаунту
     */
    @Override
    public void linkCurrentUserToEmployee(Long employeeId) {
        userAccountRepository.findByEmployeeId(employeeId)
                .ifPresent(existing -> {
                    throw new IllegalStateException("Employee is already linked to user account");
                });

        userAccountRepository.findByProviderAndSubject(PROVIDER, currentUser.subject())
                .ifPresent(existing -> {
                    throw new IllegalStateException("Current user is already linked to employee");
                });

        UserAccount userAccount = new UserAccount();
        userAccount.setProvider(PROVIDER);
        userAccount.setSubject(currentUser.subject());
        userAccount.setUsername(currentUser.username());
        userAccount.setEmail(currentUser.email());
        userAccount.setEmployeeId(employeeId);
        userAccount.setEnabled(true);
        userAccount.setCreatedAt(Instant.now());
        userAccount.setUpdatedAt(Instant.now());

        UserAccount saved = userAccountRepository.save(userAccount);

        eventPublisher.publishEvent(new UserAccountLinkedToEmployeeEvent(
                UUID.randomUUID(),
                saved.getId(),
                saved.getEmployeeId(),
                saved.getProvider(),
                saved.getSubject(),
                saved.getUsername(),
                saved.getEmail(),
                Instant.now()
        ));
    }
}
