package ru.example.portalmodulith.bootstrap.conditional;

import org.springframework.context.annotation.Conditional;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.TYPE, ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Conditional(OnModuleRemoteCondition.class)
public @interface ConditionalOnModuleRemote {
    String[] value() default {};
}
