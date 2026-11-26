package com.example.demo.dao;

import com.example.demo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User,Integer>
{
    @Query("select count(u)>0 from User u where u.userEmail=?1")
    Boolean existsByEmail(String email);

    @Query("select u from User u where u.userEmail=?1")
    Optional<User> findByEmail(String email);
}
