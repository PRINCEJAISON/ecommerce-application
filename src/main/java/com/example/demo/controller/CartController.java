package com.example.demo.controller;

import com.example.demo.dao.CartItemRepository;
import com.example.demo.dao.CartRepository;
import com.example.demo.dao.UserRepository;
import com.example.demo.entity.Cart;
import com.example.demo.entity.User;
import com.example.demo.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
@RequiredArgsConstructor
public class CartController
{
   private final CartService cartService;


   @PostMapping("add/{id}/pdt/{productId}")
   public ResponseEntity<Cart> addItem(@PathVariable int id, @PathVariable int productId)
   {
       Cart cart = cartService.addItem(id,productId);
       return ResponseEntity.status(HttpStatus.CREATED).body(cart);
   }



   @DeleteMapping("remove/item/{id}/{productId}")
   public ResponseEntity<Cart> removeItemFromCart(@PathVariable int id,@PathVariable int productId)
   {
       Cart cart=cartService.removeItem(id,productId);
       return ResponseEntity.status(HttpStatus.OK).body(cart);
   }
}
