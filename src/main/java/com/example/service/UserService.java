package com.example.service;

import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import com.example.entity.User;
import com.example.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;

@Service
//@Slf4j
public class UserService {

    private static final Logger log = LoggerFactory.getLogger(UserService.class);

    @Autowired
    private UserRepository userstore;

    public User addUser(User user) {
        log.info("Adding user: {}", user);  // ✅ changed name → user
        log.debug("Detailed debug info for user: {}", user);
        log.warn("This is a warning log for user: {}", user);
        log.error("This is an error log (simulated) for user: {}", user);

        userstore.save(user);
        return user;
    }

    public User getUserById(Long id) {
        log.info("Fetching user with id: {}", id);
        return userstore.findById(id).orElse(null);  // ✅ safer than .get()
    }
}
