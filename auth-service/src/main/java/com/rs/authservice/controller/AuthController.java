package com.rs.authservice.controller;

import com.rs.authservice.dto.LoginRequestDTO;
import com.rs.authservice.dto.LoginResponseDTO;
import com.rs.authservice.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.HttpClientErrorException;

@RestController
@AllArgsConstructor
public class AuthController {

    private UserService userService;

    @PostMapping("/login")
    @Operation(summary = "generates the token on user login")
    public ResponseEntity<LoginResponseDTO> login( @RequestBody LoginRequestDTO loginRequestDTO){
        String token = userService.generate(loginRequestDTO);
        if (token==null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        return ResponseEntity.ok(new LoginResponseDTO(token));


    }

    @GetMapping("/token")
    @Operation(summary = "Validate the token in header ")
    public ResponseEntity<Void> validate(@RequestHeader("Authorization") String authHeader){
        if(authHeader == null || !authHeader.contains("Bearer"))
             throw HttpClientErrorException.Unauthorized.create("No token in header",
                HttpStatus.FORBIDDEN,"missing-jwt-token", null,null,null);
        String token = authHeader.replace("Bearer ","");
        boolean hasValidToken = userService.validateToken(token);
        System.out.println("token @@@@@@@@@@@@@ "+token);
        return hasValidToken ? ResponseEntity.ok().build():
                ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
    }


}
