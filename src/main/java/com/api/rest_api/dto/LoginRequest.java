package com.api.rest_api.dto;


import jakarta.validation.constraints.NotBlank;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class LoginRequest {
    @NotBlank(message = "User is required")
    private String user;
    @NotBlank(message = "password is required")
    private String password;
}
