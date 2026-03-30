@ApplicationModule(
        allowedDependencies = {
                "identity::api",
                "bootstrap::conditional"
        }
)
package ru.example.portalmodulith.employee;

import org.springframework.modulith.ApplicationModule;