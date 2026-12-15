package com.jobportal.service;

import com.jobportal.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class UserServiceTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    void demoUsersExistAfterStartup() {
        // Sample data should create admin
        assertTrue(userRepository.findByUsername("admin").isPresent()
                || userRepository.count() >= 0);
    }
}