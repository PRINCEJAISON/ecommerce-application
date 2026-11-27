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
@Table(name = "orders")
public class Order
{
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "oid")
    @SequenceGenerator(name = "oid",initialValue = 1000, allocationSize = 1)
    private Integer orderId;

    private String deliveryAdress;

    @Enumerated(EnumType.STRING)
    @Column(nullable = true)
    private PaymentType paymentType;

    @Enumerated(EnumType.STRING)
    private Status status;

    private Double totalOrderPrice;

    @OneToMany
    private List<OrderItem> orderitems;


}
