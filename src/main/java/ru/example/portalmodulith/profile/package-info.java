@ApplicationModule(
        allowedDependencies = {
                "employee::api",
                "identity::api",
                "bootstrap::conditional"
        }
)
package ru.example.portalmodulith.profile;

import org.springframework.modulith.ApplicationModule;