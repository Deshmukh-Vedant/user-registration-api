package com.example.userapi;

import jakarta.validation.Valid;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
public class UserController {

    @PostMapping("/users")
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String, String> register(@Valid @RequestBody UserDTO user) {
        // the password is never sent back
        return Map.of("message", "User registered successfully", "email", user.email());
    }
}
