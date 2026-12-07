package com.secheduleproject2nd.session.service;

import com.secheduleproject2nd.session.dto.LoginRequest;
import com.secheduleproject2nd.user.entity.User;
import com.secheduleproject2nd.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import com.secheduleproject2nd.config.PasswordEncoder;

@Service
@RequiredArgsConstructor
public class SessionService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    public User login(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED, "이메일 또는 비밀번호가 일치하지 않습니다."));

        if (!passwordEncoder.matches(
                request.getPassword(), user.getPassword())) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED, "이메일 또는 비밀번호가 일치하지 않습니다.");
        }

        return user;
    }

}
