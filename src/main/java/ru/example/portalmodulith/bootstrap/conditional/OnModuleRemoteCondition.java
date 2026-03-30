package ru.example.portalmodulith.bootstrap.conditional;

import org.springframework.context.annotation.Condition;
import org.springframework.context.annotation.ConditionContext;
import org.springframework.core.type.AnnotatedTypeMetadata;

import java.util.Map;
import java.util.Set;

import static ru.example.portalmodulith.bootstrap.conditional.ConditionUtils.*;

public class OnModuleRemoteCondition implements Condition {

    @Override
    public boolean matches(ConditionContext context, AnnotatedTypeMetadata metadata) {
        Map<String, Object> attributes =
                metadata.getAnnotationAttributes(ConditionalOnModuleRemote.class.getName());

        if (attributes == null) {
            return false;
        }

        String moduleName = getStringAttribute(attributes, "value");
        if (moduleName.isBlank()) {
            return false;
        }

        Set<String> enabledModules = getEnabledModules(context.getEnvironment());

        return !enabledModules.contains(moduleName);
    }
}
