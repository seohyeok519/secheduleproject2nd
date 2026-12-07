package com.secheduleproject2nd.comment.repository;

import com.secheduleproject2nd.comment.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommentRepository extends JpaRepository<Comment,Long> {
    Long countByScheduleId(Long scheduleId);
}
