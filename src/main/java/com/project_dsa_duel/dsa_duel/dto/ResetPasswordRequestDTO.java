package com.project_dsa_duel.dsa_duel.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResetPasswordRequestDTO {

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

    @JsonAlias({"tempPassword", "otp"})
    @NotBlank(message = "Temporary password/OTP is required")
    private String tempPassword;

    @NotBlank(message = "New password is required")
    private String newPassword;
}
