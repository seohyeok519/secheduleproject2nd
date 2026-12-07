package com.secheduleproject2nd.user.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;

@Getter
public class CreateUserRequest {
    @NotBlank(message = "이름을 입력하세요")
    @Size(max = 4,message = "이름은 4자 이내로로")
    private String name;

    @NotBlank(message = "이메일을 입력해주세요")
    @Email(message = "올바른 형식으로 작성해주세요")
    private String email;

    @NotBlank(message = "비밀번호를 입력해주세요.")
    @Size(min = 8, message = "비밀번호는 8글자 이상이어야 합니다.")
    private String password;
}