package com.secheduleproject2nd.session.dto;

import lombok.Getter;

@Getter
public class LoginResponse {
    private final Long id;
    private final String email;

    public LoginResponse(Long id, String email) {
        this.id = id;
        this.email = email;
    }
}
