package com.secheduleproject2nd;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing
@SpringBootApplication
public class Secheduleproject2ndApplication {

    public static void main(String[] args) {
        SpringApplication.run(Secheduleproject2ndApplication.class, args);
    }

}
