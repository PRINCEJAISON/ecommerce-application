package com.example.demo.service;

import com.example.demo.dao.CartItemRepository;
import com.example.demo.dao.CartRepository;
import com.example.demo.dao.ProductRepository;
import com.example.demo.dao.UserRepository;
import com.example.demo.entity.Cart;
import com.example.demo.entity.CartItem;
import com.example.demo.entity.Product;
import com.example.demo.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CartService
{
    private final UserRepository userRepository;
    private final CartRepository cartRepository;
    private final ProductRepository productRepository;
    private final CartItemRepository cartItemRepository;

    public Cart addItem(int id, int productId)
    {

        Optional<User> ou = userRepository.findById(id);

        if (ou.isPresent()) {
            User user = ou.get();

            Cart cart = user.getCart();

            if (cart == null)
            {
                cart = new Cart();
                cart.setCartItems(new ArrayList<>());
            }

            Optional<Product> findProuct = productRepository.findById(productId);

            if (findProuct.isPresent()) {
                Product product = findProuct.get();

                List<CartItem> cartItems = cart.getCartItems();


                if(product.getProductQuantity()>=1)
                {
                for (CartItem item:cartItems) {

                    if (item.getCartProductId() == productId) {

                        item.setCartQuantity(item.getCartQuantity() + 1);
                        cart.setTotalAmount(cart.getTotalAmount() + item.getCartPrice());
                        product.setProductQuantity(product.getProductQuantity() - 1);
                        cartRepository.save(cart);
                        user.setCart(cart);
                        userRepository.save(user);
                        return cart;
                    }

                }
                    CartItem cartItem = new CartItem();

                    cartItem.setCartProductId(productId);
                    cartItem.setCartCategory(product.getProductCategory());
                    cartItem.setCartDescription(product.getProductDescription());
                    cartItem.setCartImageUrl(product.getProductImageUrl());
                    cartItem.setCartProductName(product.getProductName());
                    cartItem.setCartQuantity(1);
                    cartItem.setCartPrice(product.getProductPrice());
                    product.setProductQuantity(product.getProductQuantity() - 1);
                    productRepository.save(product);

                    CartItem cartItem1 = cartItemRepository.save(cartItem);

                    cart.getCartItems().add(cartItem1);
                    cart.setTotalAmount(cart.getTotalAmount() + cartItem.getCartPrice());
                    user.setCart(cart);

                    cartRepository.save(cart);
                    userRepository.save(user);

                    return cart;
                }
                else {
                    throw new RuntimeException("low stock");
                }
            }
            else
                throw new RuntimeException("no product found");
        }
        else
            throw new RuntimeException("no user found");

    }


    public Cart removeItem(int id,int productId)
    {
        Optional<User> ou = userRepository.findById(id);

        User user = ou.get();

        Cart cart=user.getCart();

        List<CartItem> items=cart.getCartItems();

        CartItem cartItem=null;

        for(CartItem item:items)
        {
            if(item.getCartProductId()==productId)
            {
                cartItem=item;
                break;
            }
        }

        Optional<Product> findProuct = productRepository.findById(productId);
        Product product = findProuct.get();

        if(cartItem.getCartQuantity()>1)
        {
            cartItem.setCartQuantity(cartItem.getCartQuantity()-1);
            product.setProductQuantity(product.getProductQuantity()+1);
        }
        else if (cartItem.getCartQuantity()==1)
        {
            product.setProductQuantity(product.getProductQuantity()+1);
            items.remove(cartItem);
        }



        cart.setCartItems(items);
        cart.setTotalAmount(updateCartAmount(cart.getCartItems()));
        cartRepository.save(cart);
        user.setCart(cart);
        userRepository.save(user);

        return cart;

    }

    public Double updateCartAmount(List<CartItem> items)
    {
        double total=0.0;
        for(CartItem i:items)
        {
            total=total+i.getCartPrice()*i.getCartQuantity();
        }


        return total;
    }

    public User removeAllCart(int id)
    {
        User user = userRepository.findById(id).orElseThrow(()-> new RuntimeException("no user exist"));

        user.setCart(null);

        return userRepository.save(user);

    }



}



