package com.example.demo.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Product
{
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "pid")
    @SequenceGenerator(name = "pid",initialValue = 3000, allocationSize = 1)
    private Integer productItemId;

    private String productName;

    private String productImageUrl;

    private Double productPrice;

    private String productDescription;

    @Min(0)
    private  Integer productQuantity;

    @Enumerated(EnumType.STRING)
    private Category productCategory;




}
