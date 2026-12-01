package com.example.demo.service;

import com.example.demo.dao.CartRepository;
import com.example.demo.dao.ProductRepository;
import com.example.demo.dao.UserRepository;
import com.example.demo.dto.RegisterRequest;
import com.example.demo.dto.UserResponse;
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

//    public User register(User user)
//    {
//        if(userRepository.existsByEmail(user.getUserEmail()))
//            throw new RuntimeException("email already exist");
//
//           return userRepository.save(user);
//    }


    public UserResponse register(RegisterRequest request)
    {
        if(userRepository.existsByEmail(request.getEmail()))
            throw new RuntimeException("email already exist");


        User user = new User();
        user.setUserName(request.getName());
        user.setUserEmail(request.getEmail());
        user.setUserPassword(request.getPassword());
        user.setUserPhone(request.getPhone());
        user.setUserRole(request.getRole());

        user=userRepository.save(user);

        return new UserResponse(user);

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
