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
public class OrderItem
{

        @Id
        @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "otid")
        @SequenceGenerator(name = "otid",initialValue = 2000, allocationSize = 1)
        private Integer orderItemItemId;

        private String orderItemProductName;

        private String orderItemProductImageUrl;

        private Double orderItemProductPrice;

        private String orderItemProductDescription;

        @Min(0)
        private  Integer orderItemproductQuantity;





    }

