package com.session18_bai1.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RegisterRequest {

    @NotBlank
    private String phone;

    @NotBlank
    private String password;

    @NotBlank
    @Email
    private String email;

    private String role;
}
