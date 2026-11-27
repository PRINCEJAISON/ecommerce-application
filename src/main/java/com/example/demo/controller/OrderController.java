package com.example.demo.controller;

import com.example.demo.entity.Order;
import com.example.demo.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RequestMapping("/order")
@RestController
public class OrderController
{
private final OrderService orderService;


@PostMapping("/create/{userid}/{address}")
public ResponseEntity<Order> createOrder(@PathVariable int userid,@PathVariable String address)
{
    Order order = orderService.createOrder(userid,address);
    return ResponseEntity.status(HttpStatus.CREATED).body(order);
}


}
