package com.MiniProject.StartUpConnect.service;



import com.MiniProject.StartUpConnect.dto.RegisterDto;
import com.MiniProject.StartUpConnect.dto.LoginDto;
import com.MiniProject.StartUpConnect.model.User;
import com.MiniProject.StartUpConnect.repository.UserRepository;
import com.MiniProject.StartUpConnect.security.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
public class AuthService {

    private final UserRepository userRepo;
    private final PasswordEncoder encoder;
    private final JwtUtil jwtUtil;

    public AuthService(UserRepository userRepo, PasswordEncoder encoder, JwtUtil jwtUtil) {
        this.userRepo = userRepo;
        this.encoder = encoder;
        this.jwtUtil = jwtUtil;
    }

    public String register(RegisterDto dto) {
        userRepo.findByEmail(dto.getEmail())
                .ifPresent(u -> { throw new RuntimeException("Email already taken"); });

        User user = new User();
        user.setEmail(dto.getEmail());
        user.setPasswordHash(encoder.encode(dto.getPassword()));
        user.setRole(dto.getRole());
        // you can copy profile / preferences from DTO if you extend it
        userRepo.save(user);

        return jwtUtil.generateToken(dto.getEmail(), dto.getRole());
    }

    public String login(LoginDto dto) {
        User user = userRepo.findByEmail(dto.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));

        if (!encoder.matches(dto.getPassword(), user.getPasswordHash())) {
            throw new RuntimeException("Invalid credentials");
        }
        return jwtUtil.generateToken(user.getEmail(), user.getRole());
    }
}
