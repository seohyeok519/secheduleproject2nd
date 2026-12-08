package com.secheduleproject2nd.schedule.controller;


import com.secheduleproject2nd.schedule.dto.*;
import com.secheduleproject2nd.schedule.service.ScheduleService;
import com.secheduleproject2nd.session.dto.SessionUser;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.data.domain.Page;
import java.util.List;

@RestController
@RequiredArgsConstructor

public class ScheduleController {
    private final ScheduleService scheduleService;

    @PostMapping("/schedules")
    public ResponseEntity<CreateScheduleResponse> createSchedule(
            @Valid  @RequestBody CreateScheduleRequest request,
            @SessionAttribute(name = "loginUser", required = false)
            SessionUser sessionUser) {

        if (sessionUser == null) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED, "로그인이 필요합니다.");
        }

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(scheduleService.save(request, sessionUser.getId()));
    }

    @GetMapping("/schedules/{scheduleId}")

    public ResponseEntity<GetScheduleResponse> getOneSchedule(
            @PathVariable Long scheduleId) {
        GetScheduleResponse result = scheduleService.getOne(scheduleId);
        return ResponseEntity.status(HttpStatus.OK).body(result);
    }

    @GetMapping("/schedules")
    public ResponseEntity<List<GetScheduleResponse>> getAllSchedule(
            @RequestParam(required = false) String name
    ){
        List<GetScheduleResponse> result = scheduleService.getAll(name);
        return ResponseEntity.status(HttpStatus.OK).body(result);
    }

    @GetMapping("/schedules/page")
    public ResponseEntity<Page<GetSchedulePageResponse>> getPageSchedule(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Page<GetSchedulePageResponse> result = scheduleService.getPage(page, size);

        return ResponseEntity.status(HttpStatus.OK).body(result);
    }

    @PutMapping("/schedules/{scheduleId}")
    public ResponseEntity<UpdateScheduleResponse> updateSchedule(
            @PathVariable Long scheduleId,
            @Valid @RequestBody UpdateScheduleRequest request,
            @SessionAttribute(name = "loginUser",required = false)
            SessionUser sessionUser){
        if (sessionUser == null) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED, "로그인이 필요합니다.");
        }

        return ResponseEntity.status(HttpStatus.OK)
                .body(scheduleService.update(scheduleId, request, sessionUser.getId()));
    }
    @DeleteMapping("/schedules/{scheduleId}")
    public ResponseEntity<Void> delete(
            @PathVariable Long scheduleId,
            @Valid @RequestBody DeleteScheduleRequest request,
            @SessionAttribute(name = "loginUser", required = false)
            SessionUser sessionUser) {

        if (sessionUser == null) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED, "로그인이 필요합니다.");
        }
        scheduleService.delete(scheduleId, request, sessionUser.getId());
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}