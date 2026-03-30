package ru.example.portalmodulith.profile;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import ru.example.portalmodulith.bootstrap.conditional.ConditionalOnModuleEnabled;

@Configuration
@ConditionalOnModuleEnabled("profile")
@ComponentScan(
        basePackages = {
                "ru.example.portalmodulith.profile.application",
//                "ru.example.portalmodulith.profile.domain",
                "ru.example.portalmodulith.profile.web"
        }
)
public class ProfileModuleConfiguration {
}
