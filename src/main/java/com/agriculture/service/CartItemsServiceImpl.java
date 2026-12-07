package com.agriculture.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.agriculture.entity.CartItems;
import com.agriculture.repository.CartItemsRepository;

@Service
public class CartItemsServiceImpl implements CartItemsService{

    @Autowired
    private CartItemsRepository cartItemRepository;

    public CartItems saveCartItem(CartItems item) {
        return cartItemRepository.save(item);
    }

    public List<CartItems> getAllCartItems() {
        return cartItemRepository.findAll();
    }

    public CartItems getCartItemById(Integer id) {
        return cartItemRepository.findById(id).orElse(null);
    }

    public void deleteCartItem(Integer id) {
        cartItemRepository.deleteById(id);
    }
}