package com.secheduleproject2nd.schedule.dto;

import com.secheduleproject2nd.user.entity.User;
import lombok.Getter;

@Getter
public class CreateScheduleRequest {

    private String title;
    private String contents;
    private String password;


}
