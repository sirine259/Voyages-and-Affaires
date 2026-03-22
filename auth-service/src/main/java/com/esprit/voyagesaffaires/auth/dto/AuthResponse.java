package com.esprit.voyagesaffaires.auth.dto;

import com.esprit.voyagesaffaires.auth.enums.Role;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuthResponse {
    
    private String token;
    private String username;
    private String email;
    private Role role;
    private String firstName;
    private String lastName;
    private Long expiresIn;
}
