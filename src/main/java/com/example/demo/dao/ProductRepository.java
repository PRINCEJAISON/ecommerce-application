package com.example.demo.dao;


import com.example.demo.entity.Category;
import com.example.demo.entity.Product;
import com.example.demo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository  extends JpaRepository<Product,Integer>
{
    @Query("select count(u)>0 from Product u where u.productName=?1")
    Boolean existsByProductName(String name);

    @Query("select u from Product u where u.productName=?1")
    Optional<User> findByProductName(String name);

    @Query("select u from Product u where u.productCategory=?1")
    List<Product> findByCategory(Category category);

}
