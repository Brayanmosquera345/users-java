package com.example.users.domain.repository;

import com.example.users.domain.model.User;

import java.util.List;
import java.util.Optional;

public interface UserRepository {
   void save(User user);
   List<User> findAll();
   Optional<User> findByEmail(String email);
}
