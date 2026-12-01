package com.example.demo.service;

import com.example.demo.dao.*;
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
    private final ProductRepository productRepository;

    public Order placeOrder(int userId, int orderId, PaymentResponse paymentResponse)
    {
        User user = userRepository.findById(userId).orElseThrow(()->new RuntimeException("no such user exist!"));

        Cart cart=user.getCart();

        List<CartItem> cartItems = cart.getCartItems();

        Order order = orderRepository.findById(orderId).orElseThrow(()->new RuntimeException("no such order exist"));
//
        if(order.getStatus().equals(Status.PLACED))
            throw new RuntimeException("Order already placed");

        if(paymentResponse.getPayment_status().equalsIgnoreCase("FAILED"))
        {
            order.setStatus(Status.CANCELLED);
            orderRepository.save(order);
            throw new RuntimeException("Payment Failed Try again");
        }

        for(CartItem item:cartItems)
        {
            Product product = productRepository.findById(item.getCartProductId()).orElseThrow(()->new RuntimeException("no such product exist"));

            if(product.getProductQuantity()<item.getCartQuantity())
                throw new RuntimeException("Item low in stock");

            product.setProductQuantity(product.getProductQuantity()-item.getCartQuantity());

            productRepository.save(product);
        }

        cart.setCartItems(null);
        order.setStatus(Status.PLACED);
        order.setPaymentType(paymentResponse.getPayment_type());

        orderRepository.save(order);
        cartRepository.save(cart);


        return order;
    }
}
