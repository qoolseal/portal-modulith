package ru.example.portalmodulith.identity.api;

import java.util.Set;

/**
 * Методы для получения информации об авторизованном юзере
 */
public interface CurrentUser {
    String subject();     // JWT sub
    String email();
    String username();
    Set<String> roles();  // без ROLE_
}
