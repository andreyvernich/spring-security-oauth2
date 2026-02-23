package org.example.securityoauth.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.securityoauth.entity.Role;
import org.example.securityoauth.entity.User;
import org.example.securityoauth.repository.UserRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserService;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.user.DefaultOAuth2User;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Collections;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class SocialAppService implements OAuth2UserService<OAuth2UserRequest, OAuth2User> {

    private final UserRepository userRepository;
    private final DefaultOAuth2UserService delegate = new DefaultOAuth2UserService();

    private boolean isAdmin(User user) {
        return (user.getEmail() != null && user.getEmail().contains("admin")) ||
                (user.getLogin() != null && user.getLogin().equalsIgnoreCase("admin"));
    }

    @Override
    @Transactional
    public OAuth2User loadUser(OAuth2UserRequest userRequest) throws OAuth2AuthenticationException {
        OAuth2User oAuth2User = delegate.loadUser(userRequest);
        String registrationId = userRequest.getClientRegistration().getRegistrationId(); // "github"

        Map<String, Object> attributes = oAuth2User.getAttributes();
        String providerId = String.valueOf(attributes.get("id"));
        String name = (String) attributes.get("name");
        String email = (String) attributes.get("email");
        String login = (String) attributes.get("login");

        User user = userRepository.findByProviderAndProviderId(registrationId, providerId)
                .orElseGet(User::new);

        if (user.getId() == null) {
            user.setProvider(registrationId);
            user.setProviderId(providerId);
        }
        user.setName(name);
        user.setEmail(email);
        user.setLogin(login);
        user.setRole(isAdmin(user) ? Role.ADMIN : Role.USER);
        userRepository.save(user);

        log.info("User authenticated: {} ({}) with role {}", user.getLogin(), user.getEmail(), user.getRole());

        return new DefaultOAuth2User(
                Collections.singleton(new SimpleGrantedAuthority("ROLE_" + user.getRole().name())),
                attributes,
                userRequest.getClientRegistration().getProviderDetails().getUserInfoEndpoint().getUserNameAttributeName()
        );
    }
}