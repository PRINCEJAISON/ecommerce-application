package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "users")
public class User
{
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "uid")
    @SequenceGenerator(name = "uid",initialValue = 5000, allocationSize = 1)
    private Integer userId;

    private String userName;

    private String userEmail;

    private Long userPhone;

    private String userPassword;

    @Enumerated(EnumType.STRING)
    private Role userRole;

    @OneToMany(cascade = CascadeType.ALL)
    private List<Order> orders;

    @OneToOne
    private Cart cart;


}
