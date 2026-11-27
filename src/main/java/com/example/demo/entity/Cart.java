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
public class Cart
{
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "cid")
    @SequenceGenerator(name = "cid",initialValue = 100, allocationSize = 1)
    private Integer cartId;

    @Column(nullable = true)
    private Double totalAmount=0.0;

    @OneToMany
    private List<CartItem> cartItems;
}
