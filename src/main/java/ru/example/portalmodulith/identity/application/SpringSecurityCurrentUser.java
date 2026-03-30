package ru.example.portalmodulith.identity.application;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;
import ru.example.portalmodulith.identity.api.CurrentUser;

import java.util.Set;
import java.util.stream.Collectors;

@Component
public class SpringSecurityCurrentUser implements CurrentUser {

    @Override
    public String subject() {
        return jwt().getSubject();
    }

    @Override
    public String username() {
        return jwt().getClaimAsString("preferred_username");
    }

    @Override
    public String email() {
        return jwt().getClaimAsString("email");
    }

    // берёт роли из уже подготовленных спрингом GrantedAuthority
    @Override
    public Set<String> roles() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null) {
            throw new IllegalStateException("Authentication not found");
        }
        return auth.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .filter(a -> a.startsWith("ROLE_"))
                .map(a -> a.substring("ROLE_".length()))
                .collect(Collectors.toSet());
    }

    private Jwt jwt() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !(auth.getPrincipal() instanceof Jwt jwt)) {
            throw new IllegalStateException("JWT principal not found");
        }
        return jwt;
    }
}
