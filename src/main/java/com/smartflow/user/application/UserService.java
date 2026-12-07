
package com.smartflow.user.application;

import com.smartflow.user.domain.User;
import com.smartflow.user.infrastructure.persistence.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Optional<User> findByEmail(String email) {
        return userRepository.findByNormalizedEmail(email);
    }
}