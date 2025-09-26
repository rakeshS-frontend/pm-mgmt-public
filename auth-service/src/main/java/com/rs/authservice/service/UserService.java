package com.rs.authservice.service;

import com.rs.authservice.dto.LoginRequestDTO;
import com.rs.authservice.model.User;
import com.rs.authservice.repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.rs.authservice.util.JwtUtil;
import java.util.Optional;

@Service
@AllArgsConstructor
@Slf4j
public class UserService {

    private UserRepository userRepository;
    private JwtUtil jwtUtil;
    private PasswordEncoder passwordEncoder;

    public String generate(LoginRequestDTO requestDTO){
        Optional<User> optionalUser = userRepository.findByEmail(requestDTO.getEmail());
        if (optionalUser.isPresent()) {
            User user = optionalUser.get();
            if (passwordEncoder.matches(requestDTO.getPassword(),user.getPassword())) {
                String jwtToken = jwtUtil.generateToken(user);
                log.info("User :- {} . Got the token - {}",user,jwtToken);
                return jwtToken;
            }

        }
        return null;
    }

    public boolean validateToken(String token){
        return jwtUtil.validateToken(token);
    }

}
