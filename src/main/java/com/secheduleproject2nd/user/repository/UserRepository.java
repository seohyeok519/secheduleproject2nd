package com.secheduleproject2nd.user.repository;

import com.secheduleproject2nd.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {
    List<User> findAllByOrderByModifiedAtDesc();
    List<User> findByNameOrderByModifiedAtDesc(String name);
    Optional<User> findByEmail(String email);

}
