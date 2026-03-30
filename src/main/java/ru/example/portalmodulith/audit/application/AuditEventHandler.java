package ru.example.portalmodulith.audit.application;

import lombok.RequiredArgsConstructor;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Component;
import ru.example.portalmodulith.identity.api.UserAccountLinkedToEmployeeEvent;

@Component
@RequiredArgsConstructor
public class AuditEventHandler {

    private final AuditWriter auditWriter;

    @ApplicationModuleListener
    public void on(UserAccountLinkedToEmployeeEvent event) {
        auditWriter.writeUserAccountLinked(event, "local");
    }
}
