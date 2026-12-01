package com.example.demo.service;

import com.example.demo.dao.*;
import com.example.demo.dto.PaymentResponse;
import com.example.demo.entity.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor

public class OrderService
{
    private final UserRepository userRepository;
    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;

    public Order createOrder(int userid, String address)
    {
        User user=userRepository.findById(userid).orElseThrow(()->new RuntimeException("user not found"));

        Cart cart = user.getCart();

        if(cart==null)
            throw new RuntimeException("no cart exist for user");


        List<CartItem> cartItems = cart.getCartItems();


        if(cartItems==null || cartItems.isEmpty())
            throw new RuntimeException("No cart items exist");

        Order order = new Order();
        order.setDeliveryAdress(address);
        order.setTotalOrderPrice(cart.getTotalAmount());
        order.setStatus(Status.PROCESSING);
        order.setPaymentType(PaymentType.PROCESSING);

         List<OrderItem> orderItems=new ArrayList<>();

        for(CartItem item:cartItems)
        {
            OrderItem orderItem = new OrderItem();
            orderItem.setOrderItemProductDescription(item.getCartDescription());
            orderItem.setOrderItemProductImageUrl(item.getCartImageUrl());
            orderItem.setOrderItemProductName(item.getCartProductName());
            orderItem.setOrderItemProductPrice(item.getCartPrice());
            orderItem.setOrderItemproductQuantity(item.getCartQuantity());

            orderItems.add(orderItem);
            orderItemRepository.save(orderItem);
        }


        order.setOrderitems(orderItems);
        orderRepository.save(order);
        user.setOrders(new ArrayList<>());
        user.getOrders().add(order);
        userRepository.save(user);
        cartRepository.save(cart);

        return order;

    }
}
