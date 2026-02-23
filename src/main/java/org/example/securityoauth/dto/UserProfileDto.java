package org.example.securityoauth.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.example.securityoauth.entity.Role;

@Data
@AllArgsConstructor
public class UserProfileDto {
    private Long id;
    private String name;
    private String login;
    private String email;
    private Role role;
    private String provider;
}
