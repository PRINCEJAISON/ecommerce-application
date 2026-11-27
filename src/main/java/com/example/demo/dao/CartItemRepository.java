package com.example.demo.dao;

import com.example.demo.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem,Integer>
{
    @Query("select count(c)>0 from CartItem c where c.cartProductId=?1")
    Boolean existsByProductId(int productid);
}
