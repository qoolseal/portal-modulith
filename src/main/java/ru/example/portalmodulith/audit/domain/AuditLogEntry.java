package ru.example.portalmodulith.audit.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(
        name = "audit_log_entry", schema = "audit",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_audit_log_entry_event_id", columnNames = "event_id")}
)
public class AuditLogEntry {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "event_id", nullable = false, updatable = false, length = 36)
    private String eventId;

    @Column(nullable = false, length = 100)
    private String eventType;

    @Column(nullable = false, length = 100)
    private String entityType;

    @Column(nullable = false, length = 100)
    private String entityId;

    @Column(nullable = false, length = 100)
    private String actor;

    @Column(length = 255)
    private String details;

    @Column(nullable = false)
    private Instant createdAt = Instant.now();
}
