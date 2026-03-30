package ru.example.portalmodulith.audit;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import ru.example.portalmodulith.bootstrap.conditional.ConditionalOnModuleEnabled;

@Configuration
@ConditionalOnModuleEnabled("audit")
@ComponentScan(
        basePackages = {
                "ru.example.portalmodulith.audit.application",
                "ru.example.portalmodulith.audit.domain"
        }
)
public class AuditModuleConfiguration {
}
