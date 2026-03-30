package ru.example.portalmodulith.bootstrap.conditional;

import org.springframework.core.env.Environment;

import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class ConditionUtils {
    private static final String MODULES_ENABLED_PROPERTY = "deployment.modules.enabled";

    public static Set<String> getEnabledModules(Environment environment) {
        return parseSet(environment.getProperty(MODULES_ENABLED_PROPERTY));
    }

    public static void validateNoIntersection(
            Set<String> first,
            Set<String> second,
            String firstName,
            String secondName
    ) {
        Set<String> intersection = first.stream()
                .filter(second::contains)
                .collect(Collectors.toSet());

        if (!intersection.isEmpty()) {
            throw new IllegalStateException(
                    "Modules " + intersection + " are present in both deployment.modules."
                            + firstName + " and deployment.modules." + secondName
            );
        }
    }

    public static Set<String> parseSet(String raw) {
        if (raw == null || raw.isBlank()) {
            return Set.of();
        }

        return Arrays.stream(raw.split(","))
                .map(String::trim)
                .map(ConditionUtils::normalize)
                .filter(value -> !value.isBlank())
                .collect(Collectors.toSet());
    }

    public static String normalize(String value) {
        return value == null ? "" : value.trim().toLowerCase(Locale.ROOT);
    }

    public static String getStringAttribute(Map<String, Object> attributes, String name) {
        if (attributes == null) {
            return "";
        }

        Object value = attributes.get(name);

        if (value == null) {
            return "";
        }

        if (value instanceof String stringValue) {
            return normalize(stringValue);
        }

        if (value instanceof String[] arrayValue) {
            if (arrayValue.length == 0) {
                return "";
            }
            return normalize(arrayValue[0]);
        }

        throw new IllegalStateException(
                "Unsupported annotation attribute type for '" + name + "': " + value.getClass().getName()
        );
    }
}
