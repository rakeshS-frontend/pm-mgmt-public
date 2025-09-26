package com.rs.apigateway;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class TOkenTrial {
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String plainPassword = "password123"; // Replace with the password to test
        String hashedPassword = "$2b$12$7hoRZfJrRKD2nIm2vHLs7OBETy.LWenXXMLKf99W8M4PUwO6KB7fu";

        if (encoder.matches(plainPassword, hashedPassword)) {
            System.out.println("Password matches!");
        } else {
            System.out.println("Password does not match.");
        }
        System.out.println("password "+encoder.encode("password1234"));
    }

}
