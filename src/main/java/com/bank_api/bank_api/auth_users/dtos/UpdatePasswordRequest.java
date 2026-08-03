package com.bank_api.bank_api.auth_users.dtos;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UpdatePasswordRequest {
    @NotBlank(message = "Old Password is required")
    private String OldPassword;
    @NotBlank(message = "Password is required")
    private String password;
}
