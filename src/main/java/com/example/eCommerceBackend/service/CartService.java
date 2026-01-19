package com.example.eCommerceBackend.service;

import com.example.eCommerceBackend.DTO.AddToCartRequest;
import com.example.eCommerceBackend.Model.CartItem;
import com.example.eCommerceBackend.Repository.CartRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartService {


    private final CartRepository cartRepository;

    public CartService(CartRepository cartRepository) {
        this.cartRepository = cartRepository;
    }

    public CartItem addToCart(AddToCartRequest request) {
        CartItem cartItem = new CartItem();
        cartItem.setUserId(request.getUserId());
        cartItem.setProductId(request.getProductId());
        cartItem.setQuantity(request.getQuantity());
        return cartRepository.save(cartItem);
    }

    public List<CartItem> getCartItemsByUser(String userId) {
        return cartRepository.findByUserId(userId);
    }

    public void clearCart(String userId) {
        List<CartItem> items = getCartItemsByUser(userId);
        cartRepository.deleteAll(items);
    }
}
