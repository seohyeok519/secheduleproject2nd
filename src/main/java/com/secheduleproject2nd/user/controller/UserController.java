package com.secheduleproject2nd.user.controller;

import com.secheduleproject2nd.user.dto.*;

import com.secheduleproject2nd.user.dto.*;
import com.secheduleproject2nd.user.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.secheduleproject2nd.session.dto.SessionUser;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequiredArgsConstructor

public class UserController {
    private final UserService userService;

    @PostMapping("/users")

    public ResponseEntity<CreateUserResponse> createUser(@Valid @RequestBody CreateUserRequest request) {
        CreateUserResponse result = userService.save(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(result);
    }

    @GetMapping("/users/{userId}")

    public ResponseEntity<GetUserResponse> getOneUser(
            @PathVariable Long userId) {
        GetUserResponse result = userService.getOne(userId);
        return ResponseEntity.status(HttpStatus.OK).body(result);
    }

    @GetMapping("/users")
    public ResponseEntity<List<GetUserResponse>> getAllUser(
            @RequestParam(required = false) String name
    ){
        List<GetUserResponse> result = userService.getAll(name);
        return ResponseEntity.status(HttpStatus.OK).body(result);
    }

    @PutMapping("/users/{userId}")
    public ResponseEntity<UpdateUserResponse> updateUser(
            @PathVariable Long userId,
            @RequestBody UpdateUserRequest request,
            @SessionAttribute(name = "loginUser", required = false)
            SessionUser sessionUser){
        UpdateUserResponse result = userService.update(userId,request);
        return ResponseEntity.status(HttpStatus.OK).body(result);
    }
    @DeleteMapping("/users/{userId}")
    public ResponseEntity<Void> delete(
            @PathVariable Long userId,
            @RequestBody DeleteUserRequest request,
            @SessionAttribute(name = "loginUser", required = false)
            SessionUser sessionUser
    ){
        if (sessionUser == null) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED, "로그인이 필요합니다.");
        }
        userService.delete(userId, request, sessionUser.getId());
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}