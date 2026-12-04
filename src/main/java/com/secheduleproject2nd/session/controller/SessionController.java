package com.secheduleproject2nd.session.controller;

import com.secheduleproject2nd.session.dto.LoginRequest;
import com.secheduleproject2nd.session.dto.LoginResponse;
import com.secheduleproject2nd.session.dto.SessionUser;
import com.secheduleproject2nd.session.service.SessionService;
import com.secheduleproject2nd.user.entity.User;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class SessionController {
    private final SessionService sessionService;
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @Valid @RequestBody LoginRequest request,
            HttpSession session) {

        User user = sessionService.login(request);

        SessionUser sessionUser = new SessionUser(
                user.getId(), user.getEmail());

        session.setAttribute("loginUser", sessionUser);

        LoginResponse response = new LoginResponse(
                user.getId(), user.getEmail());

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

}
