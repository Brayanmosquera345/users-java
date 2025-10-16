package com.example.users.application;

import com.example.users.domain.model.User;
import com.example.users.domain.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class GetUsersService {
    private final UserRepository userRepository;

    public List<User> execute() {
        return userRepository.findAll();
    }
}
