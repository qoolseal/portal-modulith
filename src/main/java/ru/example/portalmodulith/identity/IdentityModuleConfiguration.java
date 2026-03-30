package ru.example.portalmodulith.identity;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import ru.example.portalmodulith.bootstrap.conditional.ConditionalOnModuleEnabled;

@Configuration
@ConditionalOnModuleEnabled("identity")
@ComponentScan(
        basePackages = {
                "ru.example.portalmodulith.identity.application",
                "ru.example.portalmodulith.identity.domain",
//                "ru.example.portalmodulith.identity.web"
        }
)
public class IdentityModuleConfiguration {
}
