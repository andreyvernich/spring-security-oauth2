package org.example.securityoauth.service;

import lombok.RequiredArgsConstructor;
import org.example.securityoauth.dto.UserProfileDto;
import org.example.securityoauth.entity.User;
import org.example.securityoauth.repository.UserRepository;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserProfileService {
    private final UserRepository userRepository;

    public UserProfileDto getProfile(OAuth2User oAuth2User) {
        String provider = "github";
        String providerId = String.valueOf(oAuth2User.getAttribute("id"));

        User user = userRepository.findByProviderAndProviderId(provider, providerId)
                .orElseThrow(() -> new RuntimeException("User not found in db"));

        return new UserProfileDto(
                user.getId(),
                user.getName(),
                user.getLogin(),
                user.getEmail(),
                user.getRole(),
                user.getProvider()
        );
    }
}
