package org.example.auth.controller;

import org.example.auth.entity.User;
import org.example.auth.repository.UserRepository;
import org.example.auth.security.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final JwtUtil jwtUtil;

    public AuthController(UserRepository userRepository, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req) {

        User user = userRepository.findByUsername(req.getUsername())
                .orElseThrow(() -> new RuntimeException("Invalid username or password"));

        if (!user.getPassword().equals(req.getPassword())) {
            throw new RuntimeException("Invalid username or password");
        }

        String token = jwtUtil.generateToken(
                user.getUsername(),
                user.getRole(),
                user.getTenant().getCode()
        );

        Map<String, Object> resp = new HashMap<>();
        resp.put("accessToken", token);
        resp.put("tenantId", user.getTenant().getCode());
        resp.put("username", user.getUsername());
        resp.put("role", user.getRole());

        return ResponseEntity.ok(resp);
    }
}
