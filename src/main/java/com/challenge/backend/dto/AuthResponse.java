package com.challenge.backend.dto;

import com.challenge.backend.model.User;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuthResponse {
    private String token;
    @Builder.Default
    private String type = "Bearer";
    private Long userId;
    private String email;
    private String name;

    public static AuthResponse fromUser(User user, String token) {
        return AuthResponse.builder().token(token).type("Bearer").userId(user.getId())
                .email(user.getEmail()).name(user.getName()).build();
    }
}
