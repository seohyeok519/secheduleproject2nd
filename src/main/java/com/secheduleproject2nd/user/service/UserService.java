package com.secheduleproject2nd.user.service;

import com.secheduleproject2nd.user.dto.*;
import com.secheduleproject2nd.user.entity.User;
import com.secheduleproject2nd.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import com.secheduleproject2nd.config.PasswordEncoder;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;


    @Transactional
    public CreateUserResponse save(CreateUserRequest request) {
        User user = new User(
                request.getName(),
                request.getEmail(),
                passwordEncoder.encode(request.getPassword())
        );
        User saveUser = userRepository.save(user);
        return new CreateUserResponse(
                saveUser.getId(),
                saveUser.getName(),
                saveUser.getEmail(),
                saveUser.getCreatedAt(),
                saveUser.getModifiedAt()
        );
    }

    @Transactional
    public GetUserResponse getOne(Long userId) {
        User user = userRepository.findById(userId).orElseThrow(
                () -> new IllegalStateException("없는 유저")
        );
        return  new GetUserResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getCreatedAt(),
                user.getModifiedAt()
        );
    }

    @Transactional
    public List<GetUserResponse> getAll(String name) {
        List<User> users;
        if(name == null || name. isBlank()){
            users = userRepository
                    .findAllByOrderByModifiedAtDesc();
        }else {
            users = userRepository.findByNameOrderByModifiedAtDesc(name);
        }
        List<GetUserResponse> dtos = new ArrayList<>();
        for (User user : users) {
            GetUserResponse dto = new GetUserResponse(
                    user.getId(),
                    user.getName(),
                    user.getEmail(),
                    user.getCreatedAt(),
                    user.getModifiedAt()
            );
            dtos.add(dto);
        }
        return dtos;
    }

    @Transactional
    public UpdateUserResponse update(Long userId, UpdateUserRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(
                        () -> new IllegalStateException("없는 유저")      
                );
        if(!java.util.Objects.equals(
                user.getPassword(), request.getPassword())
                || request.getPassword() == null){
            throw new IllegalStateException("비밀번호가 일치하지 않습니다.");
        }
        
        user.update(
                request.getName(),
                request.getEmail()
        );
        userRepository.flush();
        return new UpdateUserResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getCreatedAt(),
                user.getModifiedAt()
        );

    }

    @Transactional
    public void delete(Long userId, DeleteUserRequest request,Long loginUserId) {

        if (!userId.equals(loginUserId)) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN, "본인의 계정만 삭제할 수 있습니다.");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(
                        () -> new IllegalStateException("없는 유저")
                );

        if (!java.util.Objects.equals(
                user.getPassword(), request.getPassword())
                || request.getPassword() == null) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "비밀번호가 일치하지 않습니다."
            );
        }

        userRepository.delete(user);
    }
}
