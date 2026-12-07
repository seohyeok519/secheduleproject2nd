package com.secheduleproject2nd.session.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;

@Getter
public class LoginRequest {

    @NotBlank(message = "이메일을 작성해주세요")
    @Email(message = "이메일 형식으로 작성해주세요")
    private String email;

    @NotBlank
    private String password;
}