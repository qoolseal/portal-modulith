package ru.example.portalmodulith.bootstrap.conditional;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Condition;
import org.springframework.context.annotation.ConditionContext;
import org.springframework.core.type.AnnotatedTypeMetadata;

import static ru.example.portalmodulith.bootstrap.conditional.ConditionUtils.*;

@Slf4j
public class OnModuleEnabledCondition implements Condition {

    private static final String MODULES_DISABLED_PROPERTY = "deployment.modules.disabled";

    @Override
    public boolean matches(ConditionContext context, AnnotatedTypeMetadata metadata) {

        var attributes = metadata.getAnnotationAttributes(ConditionalOnModuleEnabled.class.getName());
        if (attributes == null) {
            return false;
        }
        var moduleName = getStringAttribute(attributes, "value");
        if (moduleName.isBlank()) {
            return false;
        }

        var environment = context.getEnvironment();

        var enabled = getEnabledModules(environment);

        var disabled = parseSet(environment.getProperty(MODULES_DISABLED_PROPERTY));

        validateNoIntersection(enabled, disabled, "enabled", "disabled");

        if (disabled.contains(moduleName)) {
            return false;
        }

        boolean result = enabled.contains(moduleName);
        log.info("Module '{}' enabled={}, enabledModules={}", moduleName, result, enabled);

        return result;
    }

}
