package com.secheduleproject2nd.schedule.repository;

import com.secheduleproject2nd.schedule.entity.Schedule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ScheduleRepository extends JpaRepository<Schedule, Long> {
    List<Schedule> findAllByOrderByModifiedAtDesc();

    List<Schedule> findByUser_NameOrderByModifiedAtDesc(String name);


}