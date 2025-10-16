package com.example.users.application;

import com.example.users.domain.exception.DuplicateEmailException;
import com.example.users.domain.model.User;
import com.example.users.domain.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RegisterUserService {

    private final UserRepository userRepository;

    public void execute(User user) {
        userRepository.findByEmail(user.getEmail())
                .ifPresent(existing -> {
                    throw new DuplicateEmailException(user.getEmail());
                });

        userRepository.save(user);
    }

}
