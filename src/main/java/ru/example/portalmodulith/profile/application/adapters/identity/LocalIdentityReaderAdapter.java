package ru.example.portalmodulith.profile.application.adapters.identity;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import ru.example.portalmodulith.bootstrap.conditional.ConditionalOnModuleLocal;
import ru.example.portalmodulith.identity.api.UserAccountLinking;

@Component
@RequiredArgsConstructor
@ConditionalOnModuleLocal("identity")
public class LocalIdentityReaderAdapter implements IdentityReaderPort {
    private final UserAccountLinking userAccountLinking;

    @Override
    public Long currentEmployeeId() {
        return userAccountLinking.currentEmployeeId();
    }

    @Override
    public void ensureCurrentUserLinked() {
        userAccountLinking.ensureCurrentUserLinked();
    }
}
