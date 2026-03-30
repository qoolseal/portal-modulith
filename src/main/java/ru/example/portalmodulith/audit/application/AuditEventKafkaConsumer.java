package ru.example.portalmodulith.audit.application;

import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import ru.example.portalmodulith.identity.api.UserAccountLinkedToEmployeeEvent;

@Component
@RequiredArgsConstructor
public class AuditEventKafkaConsumer {
    private final AuditWriter auditWriter;

    @KafkaListener(topics = "audit.user-events", groupId = "audit-service")
    public void on(UserAccountLinkedToEmployeeEvent event) {
        auditWriter.writeUserAccountLinked(event, "kafka");
    }
}
