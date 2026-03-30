package ru.example.portalmodulith.audit.application;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.example.portalmodulith.audit.domain.AuditLogEntry;
import ru.example.portalmodulith.audit.domain.AuditLogEntryRepository;
import ru.example.portalmodulith.identity.api.UserAccountLinkedToEmployeeEvent;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuditWriter {
    private final AuditLogEntryRepository auditLogEntryRepository;

    @Transactional
    public void writeUserAccountLinked(UserAccountLinkedToEmployeeEvent event, String source) {
        if (auditLogEntryRepository.existsByEventId(event.eventId().toString())) {
            return;
        }

        AuditLogEntry entry = new AuditLogEntry();
        entry.setEventId(event.eventId().toString());
        entry.setEventType("USER_ACCOUNT_LINKED");
        entry.setEntityType("UserAccount");
        entry.setEntityId(String.valueOf(event.userAccountId()));
        entry.setActor(event.subject());
        entry.setDetails(buildDetails(event, source));

        try {
            auditLogEntryRepository.save(entry);
        } catch (DataIntegrityViolationException ex) {
            log.warn("Получен дубликат события {}", event.eventId().toString());
        }
    }

    private String buildDetails(UserAccountLinkedToEmployeeEvent event, String source) {
        return "User account linked to employeeId=%s, provider=%s, username=%s, email=%s. Source=%s"
                .formatted(
                        event.employeeId(),
                        event.provider(),
                        event.username(),
                        event.email(),
                        source
                );
    }
}
