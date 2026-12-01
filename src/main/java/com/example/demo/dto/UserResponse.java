package com.example.demo.dto;

import com.example.demo.entity.Role;
import com.example.demo.entity.User;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.stereotype.Service;

@NoArgsConstructor
@Setter
@Getter
public class UserResponse
{
    private int id;
    private String name;
    private String email;
    private String password;
    private Role role;

    public UserResponse(User user)
    {
        name = user.getUserName();
        email = user.getUserEmail();
        password = user.getUserPassword();
        role = user.getUserRole();

    }
}
