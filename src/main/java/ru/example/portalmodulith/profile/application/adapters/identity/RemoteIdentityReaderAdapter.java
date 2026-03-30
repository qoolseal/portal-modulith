package ru.example.portalmodulith.profile.application.adapters.identity;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
import ru.example.portalmodulith.bootstrap.conditional.ConditionalOnModuleLocal;
import ru.example.portalmodulith.bootstrap.conditional.ConditionalOnModuleRemote;
import ru.example.portalmodulith.identity.api.UserAccountLinking;

@Component
@RequiredArgsConstructor
@Primary
@ConditionalOnModuleRemote("identity")
public class RemoteIdentityReaderAdapter implements IdentityReaderPort {

    @Override
    public Long currentEmployeeId() {
        // rest-вызов identity модуля
        return 0L;
    }

    @Override
    public void ensureCurrentUserLinked() {
        // rest-вызов для быстрой синхронной проверки
    }
}
