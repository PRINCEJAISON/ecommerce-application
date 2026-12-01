package com.example.demo.dto;

import com.example.demo.entity.Role;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterRequest
{
    private String name;
    private String email;
    private String password;
    private Role role;
    private Long phone;

}
