package ru.example.portalmodulith.profile.application.adapters.identity;

public interface IdentityReaderPort {
    Long currentEmployeeId();
    void ensureCurrentUserLinked();
}
