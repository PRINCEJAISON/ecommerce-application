package com.example.demo.service;

import com.example.demo.dao.CartRepository;
import com.example.demo.dao.ProductRepository;
import com.example.demo.dao.UserRepository;
import com.example.demo.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService
{
    private final UserRepository userRepository;
    private final CartRepository cartRepository;
    private final ProductRepository productRepository;

    public User register(User user)
    {
        if(userRepository.existsByEmail(user.getUserEmail()))
            throw new RuntimeException("email already exist");

           return userRepository.save(user);
    }


    public User login(String email,String password)
    {
        Optional<User> ou = userRepository.findByEmail(email);

        if(ou.isPresent())
        {
            if(ou.get().getUserPassword().equals(password))
                return ou.get();
            else
                throw new RuntimeException("Wrong Password");
        }
        else
        {
            throw new RuntimeException("user not exist");
        }
    }






}
