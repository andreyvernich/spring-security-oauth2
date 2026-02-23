package org.example.securityoauth.controller;

import lombok.AllArgsConstructor;
import org.example.securityoauth.dto.UserProfileDto;
import org.example.securityoauth.service.UserProfileService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@AllArgsConstructor
@RestController
public class UserController {

    private final UserProfileService profileService;

    @GetMapping("/user")
    public UserProfileDto user(@AuthenticationPrincipal OAuth2User principal) {
        if (principal == null) {
            throw new RuntimeException("Not authenticated");
        }
        return profileService.getProfile(principal);
    }
}
