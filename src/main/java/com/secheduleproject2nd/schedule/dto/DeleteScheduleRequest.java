package com.secheduleproject2nd.schedule.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;

@Getter
public class DeleteScheduleRequest {

    @NotBlank(message = "비밀번호를 입력하세요")
    private String password;
}
