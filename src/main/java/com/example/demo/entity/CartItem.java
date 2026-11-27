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
public class CartItem
{
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "ciid")
    @SequenceGenerator(name = "ciid",initialValue = 500, allocationSize = 1)
    private Integer cartItemId;

    private Integer cartProductId;

    private String cartProductName;

    private String cartImageUrl;

    private Double cartPrice;

    private String cartDescription;

    @Min(0)
    private Integer cartQuantity;

    @Enumerated(EnumType.STRING)
    private Category cartCategory;

}
