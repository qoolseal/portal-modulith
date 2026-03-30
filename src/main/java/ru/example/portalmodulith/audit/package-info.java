@ApplicationModule(
        allowedDependencies = {
                "identity::api",
                "employee::api",
                "profile::api",
                "bootstrap::conditional"
        }
)
package ru.example.portalmodulith.audit;

import org.springframework.modulith.ApplicationModule;