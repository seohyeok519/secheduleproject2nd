package com.secheduleproject2nd.schedule.entity;

import com.secheduleproject2nd.common.entity.BaseEntity;
import com.secheduleproject2nd.user.entity.User;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Entity
@Table(name = "schedule")

@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Schedule extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(length = 30, nullable = false)
    private String title;
    @Column(length = 200,nullable = false)
    private String content;
    private String password;


    public Schedule(String title, String content,
                    User user, String password) {
        this.title = title;
        this.content = content;
        this.user = user;
        this.password = password;
    }

    public void update(String title ) {
        this.title = title;


    }
}