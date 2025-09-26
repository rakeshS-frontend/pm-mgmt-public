package com.rs.authservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginRequestDTO {

    @Email(message = "proper email required")
    @NotBlank(message = "Email Required")
    public String email;

    @NotBlank(message = "Email Required")
    @Size(min = 1,message = "min 1 char")
    public String password;


}
