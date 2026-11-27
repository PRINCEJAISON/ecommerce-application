package com.example.demo.controller;

import com.example.demo.entity.Category;
import com.example.demo.entity.Product;
import com.example.demo.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RestController
@RequiredArgsConstructor
public class ProductController
{
    private final ProductService productService;

    @PostMapping("/create")
    public ResponseEntity<Product> create(@RequestBody Product product)
    {
        Product created=productService.create(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("findById/{id}")
    public ResponseEntity<Product> findProductById(@PathVariable int id)
    {
        Product found = productService.findProductById(id);
        return ResponseEntity.status(HttpStatus.OK).body(found);
    }

    @GetMapping("find/{category}")
    public ResponseEntity<List<Product>> findProductById(@PathVariable Category category)
    {
         List<Product> found = productService.findProductByCategory(category);
        return ResponseEntity.status(HttpStatus.OK).body(found);
    }

    @GetMapping("find/all")
    public ResponseEntity<List<Product>> findAllProducts()
    {
        List<Product> found = productService.findAllProducts();
        return ResponseEntity.status(HttpStatus.OK).body(found);
    }

    @PutMapping("update/{id}/price/{price}")
    public ResponseEntity<Product> updatePrice(@PathVariable int id ,@PathVariable double price)
    {
        Product updated = productService.updatePrice(id, price);
        return ResponseEntity.status(HttpStatus.CREATED).body(updated);
    }

    @PutMapping("increase/{id}/quantity/{quantity}")
    public ResponseEntity<Product> increaseStock(@PathVariable int id,@PathVariable int quantity)
    {
        Product increased = productService.increaseStock(id,quantity);
        return ResponseEntity.status(HttpStatus.CREATED).body(increased);
    }


    @PutMapping("decrease/{id}/quantity/{quantity}")
    public ResponseEntity<Product> decreaseStock(@PathVariable int id,@PathVariable int quantity)
    {
        Product decreased = productService.decreaseStock(id,quantity);
        return ResponseEntity.status(HttpStatus.CREATED).body(decreased);
    }


    @DeleteMapping("remove/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable int id)
    {
        String deleted = productService.removeProduct(id);
        return ResponseEntity.status(HttpStatus.OK).body(deleted);
    }







}
