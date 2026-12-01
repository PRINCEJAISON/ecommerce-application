package com.example.demo.controller;

import com.example.demo.dto.PaymentResponse;
import com.example.demo.entity.Order;
import com.example.demo.service.OrderService;
import com.example.demo.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RequestMapping("/order")
@RestController
public class OrderController
{
private final OrderService orderService;
private final PaymentService paymentService;

@PostMapping("/create/{userid}/{address}")
public ResponseEntity<Order> createOrder(@PathVariable int userid,@PathVariable String address)
{
    Order order = orderService.createOrder(userid,address);
    return ResponseEntity.status(HttpStatus.CREATED).body(order);
}

@PostMapping("/place/{userid}/{orderid}")
public ResponseEntity<Order> placeOrder(@PathVariable int userid, @PathVariable int orderid, @RequestBody PaymentResponse paymentResponse)
{
    Order order = paymentService.placeOrder(userid,orderid,paymentResponse);
    return ResponseEntity.status(HttpStatus.ACCEPTED).body(order);
}

}
