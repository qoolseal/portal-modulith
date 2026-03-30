package ru.example.portalmodulith.employee;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import ru.example.portalmodulith.bootstrap.conditional.ConditionalOnModuleEnabled;

@Configuration
@ConditionalOnModuleEnabled("employee")
@ComponentScan(
        basePackages = {
                "ru.example.portalmodulith.employee.application",
                "ru.example.portalmodulith.employee.domain",
                "ru.example.portalmodulith.employee.web"
        }
)
public class EmployeeModuleConfiguration {
}
