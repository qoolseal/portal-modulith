package ru.example.portalmodulith.identity.domain;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserAccountRepository extends JpaRepository<UserAccount, Long> {
    Optional<UserAccount> findByProviderAndSubject(String provider, String subject);
    Optional<UserAccount> findByEmployeeId(Long employeeId);
}
