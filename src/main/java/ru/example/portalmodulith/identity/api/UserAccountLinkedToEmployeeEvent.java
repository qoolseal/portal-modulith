package ru.example.portalmodulith.identity.api;

import org.springframework.modulith.events.Externalized;

import java.time.Instant;
import java.util.UUID;

/**
 * Событие означает: текущий пользователь впервые был успешно привязан к сотруднику.
 * @param userAccountId
 * @param employeeId
 * @param provider
 * @param subject идентификатор пользователя у провайдера
 * @param username
 * @param email
 * @param linkedAt
 */
@Externalized("audit.user-events")
public record UserAccountLinkedToEmployeeEvent(
        UUID eventId,
        Long userAccountId,
        Long employeeId,
        String provider,
        String subject,
        String username,
        String email,
        Instant linkedAt
) {
}
