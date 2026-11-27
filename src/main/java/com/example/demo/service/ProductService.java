package com.example.demo.service;

import com.example.demo.dao.ProductRepository;
import com.example.demo.entity.Category;
import com.example.demo.entity.Product;
import com.example.demo.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductService
{
    private final ProductRepository productRepository;

    public Product create(Product product)
    {

            if(productRepository.existsByProductName(product.getProductName()))
                throw new RuntimeException("email already exist");

            return productRepository.save(product);
    }

    public Product findProductById(int id)
    {

        Optional<Product> op = productRepository.findById(id);

        if(op.isPresent())
            return op.get();
        else
            throw new RuntimeException("No product exist");
    }

    public List<Product> findProductByCategory(Category category)
    {
        List<Product> op = productRepository.findByCategory(category);

        if(op.isEmpty())
            throw new RuntimeException("No product exist");
         else
             return op;
    }

    public List<Product> findAllProducts()
    {
        List<Product> op = productRepository.findAll();

        if(op.isEmpty())
            throw new RuntimeException("No product exist");
        else
            return op;
    }

    public Product updatePrice(int id ,double price)
    {
        Product p =findProductById(id);
        p.setProductPrice(price);
        return productRepository.save(p);
    }

    public Product increaseStock(int id , int quantity)
    {
        Product p = findProductById(id);
        p.setProductQuantity(p.getProductQuantity()+quantity);
        return productRepository.save(p);
    }

    public Product decreaseStock(int id , int quantity)
    {
        Product p = findProductById(id);
        if(p.getProductQuantity() >0)
        p.setProductQuantity(p.getProductQuantity()-quantity);
        else
            throw new RuntimeException("product quantity cannot be less than 0");
        return productRepository.save(p);
    }


    public String removeProduct(int id)
    {
        Product p = findProductById(id);
        productRepository.delete(p);
        return "ok";
    }



}
