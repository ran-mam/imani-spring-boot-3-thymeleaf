package com.back.test.dto;

import com.back.test.modal.Role;
import com.back.test.modal.Sex;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserReq {

    @NotBlank(message = "please insert your firstname")
    private String firstName;

    @NotBlank(message = "please insert your lastName")
    private String lastName;

    @NotBlank(message = "please insert your email")
    @Email(message = "email invalid")
    private String email;

    @NotBlank(message = "please insert your password")
    @Size(min = 6, max = 15, message = "Password must be at least 6 to 15 characters")
    private String password;

    @NotBlank(message = "please insert confirm password")
    @Size(min = 6, max = 15, message = "Password must be at least 6 to 15 characters")
    private String confirmPassword;

    @NotBlank(message = "please insert your phone number")
    private String phone;

    private Sex sex;

    @NotBlank(message = "please insert your phone pseudo")
    private String pseudo;

    private Role role;

    private String avatar;

}
