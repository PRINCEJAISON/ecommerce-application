package com.example.demo.service;

import com.example.demo.dao.CartItemRepository;
import com.example.demo.dao.CartRepository;
import com.example.demo.dao.OrderRepository;
import com.example.demo.dao.UserRepository;
import com.example.demo.dto.PaymentResponse;
import com.example.demo.entity.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PaymentService
{
    private final UserRepository userRepository;
    private final OrderRepository orderRepository;
    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final OrderService orderService;

    public Order placeOrder(int userId, int orderId, PaymentResponse paymentResponse)
    {
        User user = userRepository.findById(userId).orElseThrow(()->new RuntimeException("no such user exist!"))

        Cart cart=user.getCart();

        List<CartItem> cartItems = cart.getCartItems();

        Order order = orderRepository.findById(orderId).orElseThrow(()->new RuntimeException("no such order exist"));

        if(paymentResponse.getPayment_status().equalsIgnoreCase("FAILED"))
        {
            order.setStatus(Status.CANCELLED);
            orderRepository.save(order);
            throw new RuntimeException("Payment Failed Try again");
        }

        orderService.createOrder()



    }
}
