package com.secheduleproject2nd.schedule.dto;

import lombok.Getter;
import java.time.LocalDateTime;

@Getter
public class GetSchedulePageResponse {

    private final String title;
    private final String contents;
    private final long commentCount;
    private final LocalDateTime createdAt;
    private final LocalDateTime modifiedAt;
    private final String name;

    public GetSchedulePageResponse(
            String title,
            String contents,
            long commentCount,
            LocalDateTime createdAt,
            LocalDateTime modifiedAt,
            String name) {

        this.title = title;
        this.contents = contents;
        this.commentCount = commentCount;
        this.createdAt = createdAt;
        this.modifiedAt = modifiedAt;
        this.name = name;
    }
}