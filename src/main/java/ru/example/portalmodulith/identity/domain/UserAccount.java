package ru.example.portalmodulith.identity.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

import java.time.Instant;

/**
 * Аккаунты сотрудников
 */
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(
        name = "user_account",
        schema = "identity",
        uniqueConstraints = {
                @UniqueConstraint(name = "uq_user_account_provider_subject", columnNames = {"provider", "subject"}),
                @UniqueConstraint(name = "uq_user_account_employee_id", columnNames = {"employee_id"})
        },
        indexes = {
                @Index(name = "ix_user_account_subject", columnList = "subject"),
                @Index(name = "ix_user_account_email", columnList = "email")
        }
)
public class UserAccount {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Для будущего: KEYCLOAK, AD, SAML и т.п.
     * Сейчас KEYCLOAK.
     */
    @Column(nullable = false, length = 30)
    private String provider;

    /**
     * OIDC sub - главный стабильный идентификатор пользователя у провайдера.
     */
    @Column(nullable = false, length = 128)
    private String subject;

    /**
     * Связь с сотрудником в базе Employee
     */
    @Column(name = "employee_id", nullable = false, unique = true)
    private Long employeeId;

    /**
     * Кешируем для удобства отображения/поиска
     */
    @Column(length = 255)
    private String username;

    @Column(length = 255)
    private String email;

    @Column(nullable = false)
    private boolean enabled = true;

    @Column(nullable = false)
    private Instant createdAt = Instant.now();

    @Column(nullable = false)
    private Instant updatedAt = Instant.now();

    @PreUpdate
    public void preUpdate() {
        this.updatedAt = Instant.now();
    }
}