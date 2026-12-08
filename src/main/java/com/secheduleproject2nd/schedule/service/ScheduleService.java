package com.secheduleproject2nd.schedule.service;

import com.secheduleproject2nd.schedule.dto.*;
import com.secheduleproject2nd.schedule.entity.Schedule;
import com.secheduleproject2nd.schedule.repository.ScheduleRepository;
import com.secheduleproject2nd.user.entity.User; // 추가
import com.secheduleproject2nd.user.repository.UserRepository; // 추가
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import com.secheduleproject2nd.comment.repository.CommentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.PageImpl;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ScheduleService {
    private final ScheduleRepository scheduleRepository;
    private final UserRepository userRepository;
    private final CommentRepository commentRepository;
    @Transactional
    public CreateScheduleResponse save(CreateScheduleRequest request, Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalStateException("유저가 존재하지 않습니다."));

        Schedule schedule = new Schedule(
                request.getTitle(),
                request.getContents(),
                user,
                request.getPassword()
        );

        Schedule savedSchedule = scheduleRepository.save(schedule);

        return new CreateScheduleResponse(
                savedSchedule.getId(),
                savedSchedule.getUser().getId(),
                savedSchedule.getTitle(),
                savedSchedule.getUser().getName(),
                savedSchedule.getContent(),
                savedSchedule.getCreatedAt(),
                savedSchedule.getModifiedAt()
        );
    }

    @Transactional(readOnly = true)
    public GetScheduleResponse getOne(Long scheduleId) {
        Schedule schedule = scheduleRepository.findById(scheduleId).orElseThrow(
                () -> new IllegalStateException("없는 일정")
        );
        return new GetScheduleResponse(
                schedule.getId(),
                schedule.getUser().getId(), // 추가
                schedule.getTitle(),
                schedule.getUser().getName(), // 수정
                schedule.getContent(),
                schedule.getCreatedAt(),
                schedule.getModifiedAt()
        );
    }

    @Transactional(readOnly = true)
    public List<GetScheduleResponse> getAll(String name) {
        List<Schedule> schedules;

        if (name == null || name.isBlank()) {
            schedules = scheduleRepository
                    .findAllByOrderByModifiedAtDesc();
        } else {
            schedules = scheduleRepository
                    .findByUser_NameOrderByModifiedAtDesc(name); // 수정
        }


        List<GetScheduleResponse> dtos = new ArrayList<>();

        for (Schedule schedule : schedules) {
            GetScheduleResponse dto = new GetScheduleResponse(
                    schedule.getId(),
                    schedule.getUser().getId(), // 추가
                    schedule.getTitle(),
                    schedule.getUser().getName(), // 수정
                    schedule.getContent(),
                    schedule.getCreatedAt(),
                    schedule.getModifiedAt()
            );
            dtos.add(dto);
        }
        return dtos;
    }
    @Transactional(readOnly = true)
    public Page<GetSchedulePageResponse> getPage(int page, int size) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("modifiedAt").descending()
        );

        Page<Schedule> schedules = scheduleRepository.findAll(pageable);

        List<GetSchedulePageResponse> dtos = new ArrayList<>();

        for (Schedule schedule : schedules) {

            Long commentCount = commentRepository
                    .countByScheduleId(schedule.getId());

            GetSchedulePageResponse dto = new GetSchedulePageResponse(
                    schedule.getTitle(),
                    schedule.getContent(),
                    commentCount,
                    schedule.getCreatedAt(),
                    schedule.getModifiedAt(),
                    schedule.getUser().getName()
            );

            dtos.add(dto);
        }

        return new PageImpl<>(
                dtos,
                pageable,
                schedules.getTotalElements()
        );
    }

    @Transactional
    public UpdateScheduleResponse update(
            Long scheduleId, UpdateScheduleRequest request,
            Long userId) {
        Schedule schedule = scheduleRepository.findById(scheduleId)
                .orElseThrow(
                        () -> new IllegalStateException("없는 일정")
                );
        if (!schedule.getUser().getId().equals(userId)) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN, "본인의 일정만 수정할 수 있습니다.");
        }

        if (!java.util.Objects.equals(
                schedule.getPassword(), request.getPassword())
                || request.getPassword() == null) {
            throw new IllegalStateException("비밀번호가 일치하지 않습니다.");
        }

        schedule.update(
                request.getTitle()
        );

        scheduleRepository.flush();
        return new UpdateScheduleResponse(
                schedule.getId(),
                schedule.getUser().getId(), // 추가
                schedule.getTitle(),
                schedule.getUser().getName(), // 추가
                schedule.getContent(),
                schedule.getCreatedAt(),
                schedule.getModifiedAt()
        );
    }

    @Transactional
    public void delete(Long scheduleId, DeleteScheduleRequest request, Long userId) {
        Schedule schedule = scheduleRepository.findById(scheduleId)
                .orElseThrow(
                        () -> new IllegalStateException("없는 일정")
                );
        if (!schedule.getUser().getId().equals(userId)) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN, "본인의 일정만 삭제할 수 있습니다.");
        }

        if (!java.util.Objects.equals(
                schedule.getPassword(), request.getPassword())
                || request.getPassword() == null) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "비밀번호가 일치하지 않습니다."
            );
        }

        scheduleRepository.delete(schedule);
    }
}