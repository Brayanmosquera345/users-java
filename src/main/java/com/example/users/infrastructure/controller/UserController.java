package com.example.users.infrastructure.controller;

import com.example.users.application.GetUsersService;
import com.example.users.application.RegisterUserService;
import com.example.users.domain.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RequiredArgsConstructor
@RestController
@RequestMapping("/users")
public class UserController {

    private final GetUsersService getUsersService;
    private final RegisterUserService registerUserService;

    @PostMapping
    public ResponseEntity<?> registerUser(@RequestBody User user) {
        registerUserService.execute(user);
        return ResponseEntity.ok(Map.of("message", "Usuario registrado exitosamente"));
    }

    @GetMapping
    public ResponseEntity<List<User>> getUsers() {
        return ResponseEntity.ok(getUsersService.execute());
    }
}
