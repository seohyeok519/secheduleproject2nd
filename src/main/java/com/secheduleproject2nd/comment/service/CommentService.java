package com.secheduleproject2nd.comment.service;

import com.secheduleproject2nd.comment.dto.CommentGetResponse;
import com.secheduleproject2nd.comment.dto.CommentSaveRequest;
import com.secheduleproject2nd.comment.dto.CommentSaveResponse;
import com.secheduleproject2nd.comment.entity.Comment;
import com.secheduleproject2nd.comment.repository.CommentRepository;
import com.secheduleproject2nd.schedule.entity.Schedule;
import com.secheduleproject2nd.schedule.repository.ScheduleRepository;
import com.secheduleproject2nd.user.entity.User;
import com.secheduleproject2nd.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final ScheduleRepository scheduleRepository;
    private final CommentRepository commentRepository;
    private final UserRepository userRepository;

    @Transactional
    public CommentSaveResponse save(
            Long scheduleId,
            CommentSaveRequest request,
            Long userId
    ) {
        Schedule schedule = scheduleRepository.findById(scheduleId)
                .orElseThrow(
                        () -> new IllegalStateException("없는 일정")
                );
        User user = userRepository.findById(userId)
                .orElseThrow(
                        () -> new IllegalStateException("없는 유저")
                );
        Comment comment = new Comment(
                request.getContent(),
                user,
                schedule
        );

        Comment savedComment = commentRepository.save(comment);

        return new CommentSaveResponse(
                savedComment.getId(),
                savedComment.getContent(),
                savedComment.getUser().getId(),
                savedComment.getSchedule().getId(),
                savedComment.getCreatedAt(),
                savedComment.getModifiedAt()
        );
    }

    @Transactional(readOnly = true)
    public List<CommentGetResponse> getAll() {
        List<Comment> comments = commentRepository.findAll();
        List<CommentGetResponse> responses = new ArrayList<>();

        for (Comment comment : comments) {
            responses.add(new CommentGetResponse(
                    comment.getId(),
                    comment.getContent(),
                    comment.getUser().getId(),
                    comment.getSchedule().getId(),
                    comment.getCreatedAt(),
                    comment.getModifiedAt()
            ));
        }
        return responses;
    }
}