package com.DOOM.doomdb.service;

import com.DOOM.doomdb.dto.LoginRequest;
import com.DOOM.doomdb.dto.SignupRequest;
import com.DOOM.doomdb.entity.User;
import com.DOOM.doomdb.repository.UserRepository;
import com.DOOM.doomdb.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    public String signup(SignupRequest request){
        if(userRepository.findByUsername(request.getUsername()).isPresent()){
            return "Username already taken!";
        }
        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole("USER");
        userRepository.save(user);
        return "User registraered successfully!";
    }
    public String login(LoginRequest request){
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found!"));
        if(!passwordEncoder.matches(request.getPassword(), user.getPassword())){
            return "Wrong password";
        }
        return jwtUtil.generationToken(user.getUsername());
    }
}
