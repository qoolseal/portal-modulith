@ApplicationModule(
        allowedDependencies = {
                "employee::api",
                "bootstrap::conditional"
        }
)
package ru.example.portalmodulith.identity;

import org.springframework.modulith.ApplicationModule;