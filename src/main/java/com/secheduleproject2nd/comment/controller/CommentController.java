package com.secheduleproject2nd.comment.controller;

import com.secheduleproject2nd.comment.dto.CommentGetResponse;
import com.secheduleproject2nd.comment.dto.CommentSaveRequest;
import com.secheduleproject2nd.comment.dto.CommentSaveResponse;
import com.secheduleproject2nd.comment.service.CommentService;
import com.secheduleproject2nd.session.dto.SessionUser;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;

    @PostMapping("/schedules/{scheduleId}/comments")
    public ResponseEntity<CommentSaveResponse> save(
            @PathVariable Long scheduleId,
            @Valid @RequestBody CommentSaveRequest request,
            @SessionAttribute(name = "loginUser") SessionUser sessionUser
    ) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(commentService.save(
                        scheduleId, request, sessionUser.getId()
                ));
    }
    @GetMapping("/comments")
    public ResponseEntity<List<CommentGetResponse>> getall()
    {
        return ResponseEntity.status(HttpStatus.OK).body(commentService.getAll());
    }

}