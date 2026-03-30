package ru.example.portalmodulith.profile.web;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.example.portalmodulith.profile.api.MyProfileResponse;
import ru.example.portalmodulith.profile.application.ProfileApplicationService;

/**
 * Endpoints для получения профиля
 */
@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/profile")
public class ProfileController {

    private final ProfileApplicationService profileApplicationService;

    @GetMapping("/me")
    @PreAuthorize("hasRole('USER')")
    public MyProfileResponse getMyProfile() {
        return profileApplicationService.getMyProfile();
    }
}
