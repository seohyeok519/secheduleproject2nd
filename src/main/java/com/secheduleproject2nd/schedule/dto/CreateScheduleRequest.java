package com.secheduleproject2nd.schedule.dto;

import com.secheduleproject2nd.user.entity.User;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;

@Getter
public class CreateScheduleRequest {

    @NotBlank(message = "제목을 입력해주세요")
    @Size(max = 30,message = "제목은 30자 이내로 해주세요")
    private String title;

    @NotBlank(message = "내용을 입력해주세요")
    @Size(max = 200,message = "200자 이내로 적어주세요")
    private String contents;
    @NotBlank(message =  "비밀번호를 입력해주세요")
    private String password;


}
