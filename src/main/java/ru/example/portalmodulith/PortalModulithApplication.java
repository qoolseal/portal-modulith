package ru.example.portalmodulith;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Import;
import ru.example.portalmodulith.audit.AuditModuleConfiguration;
import ru.example.portalmodulith.employee.EmployeeModuleConfiguration;
import ru.example.portalmodulith.identity.IdentityModuleConfiguration;
import ru.example.portalmodulith.profile.ProfileModuleConfiguration;

/**
 * Для Spring Modulith обязательно @SpringBootApplication в корневом пакете лежит
 */
@SpringBootApplication(scanBasePackages = "ru.example.portalmodulith.bootstrap")
@Import({
        AuditModuleConfiguration.class,
        EmployeeModuleConfiguration.class,
        IdentityModuleConfiguration.class,
        ProfileModuleConfiguration.class
//        HrModuleConfiguration.class
})
public class PortalModulithApplication {

    public static void main(String[] args) {
        SpringApplication.run(PortalModulithApplication.class, args);
    }

}
