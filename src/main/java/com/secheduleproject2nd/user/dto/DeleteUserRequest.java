package com.secheduleproject2nd.user.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;

@Getter
public class DeleteUserRequest {
    @NotBlank(message = "비밀번호를 입력하세요")
    private String password;
}
