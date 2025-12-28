package com.codegnan.controller;
import com.codegnan.entity.User;
import com.codegnan.repo.UserRepo;
import com.codegnan.security.JwtUtil;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserRepo userRepo;
    private final JwtUtil jwtUtil;
    private final BCryptPasswordEncoder encoder;

    public AuthController(UserRepo userRepo, JwtUtil jwtUtil, BCryptPasswordEncoder encoder) {
        this.userRepo = userRepo;
        this.jwtUtil = jwtUtil;
        this.encoder = encoder;
    }
    @PostMapping("/register")
    public String register(@RequestBody User user) {
        user.setPassword(encoder.encode(user.getPassword()));
        userRepo.save(user);
        return "User Registered Successfully";
    }
    @PostMapping("/login")
    public Map<String, String> login(@RequestBody User request) {
        User user = userRepo.findByUsername(request.getUsername());
         if (user == null || !encoder.matches(request.getPassword(), user.getPassword())) {
            return Map.of("error","Invalid Credentials");
        }
        String token = jwtUtil.generateToken(user.getUsername(), user.getRoles());
        return Map.of("token", token);
    }
}
