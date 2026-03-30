package ru.example.portalmodulith.audit.domain;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AuditLogEntryRepository extends JpaRepository<AuditLogEntry, Long> {
    List<AuditLogEntry> findAllByOrderByIdAsc();
    boolean existsByEventId(String eventId);
}
